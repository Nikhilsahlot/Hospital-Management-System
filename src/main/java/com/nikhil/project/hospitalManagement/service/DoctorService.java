package com.nikhil.project.hospitalManagement.service;

import com.nikhil.project.hospitalManagement.dto.CreateDepartmentRequestDto;
import com.nikhil.project.hospitalManagement.dto.DoctorResponseDto;
import com.nikhil.project.hospitalManagement.dto.OnboardDoctorRequestDto;
import com.nikhil.project.hospitalManagement.dto.UpdateDoctorRequestDto;
import com.nikhil.project.hospitalManagement.entity.Department;
import com.nikhil.project.hospitalManagement.entity.Doctor;
import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.entity.type.RoleType;
import com.nikhil.project.hospitalManagement.repository.DepartmentRepository;
import com.nikhil.project.hospitalManagement.repository.DoctorRepository;
import com.nikhil.project.hospitalManagement.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public List<DoctorResponseDto> getAllDoctors(Integer pageNumber, Integer pageSize) {
        return doctorRepository.findAll(PageRequest.of(pageNumber, pageSize))
                .stream()
                .map(doctor -> modelMapper.map(doctor, DoctorResponseDto.class))
                .collect(Collectors.toList());
    }

    public DoctorResponseDto getDoctorById(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with ID: " + doctorId));
        return modelMapper.map(doctor, DoctorResponseDto.class);
    }

    @Transactional
    public DoctorResponseDto onBoardNewDoctor(OnboardDoctorRequestDto onBoardDoctorRequestDto) {
        User user = userRepository.findById(onBoardDoctorRequestDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + onBoardDoctorRequestDto.getUserId()));

        if(doctorRepository.existsById(onBoardDoctorRequestDto.getUserId())) {
            throw new IllegalArgumentException("Already a doctor");
        }

        Doctor doctor = Doctor.builder()
                .name(onBoardDoctorRequestDto.getName())
                .specialization(onBoardDoctorRequestDto.getSpecialization())
                .experience(onBoardDoctorRequestDto.getExperience())
                .user(user)
                .email(onBoardDoctorRequestDto.getEmail())
                .build();

        user.getRoles().add(RoleType.DOCTOR);

        return modelMapper.map(doctorRepository.save(doctor), DoctorResponseDto.class);
    }

    // Update doctor info
    @Transactional
    public DoctorResponseDto updateDoctor(Long id, UpdateDoctorRequestDto request) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with ID: " + id));

        doctor.setName(request.getName());
        doctor.setSpecialization(request.getSpecialization());

        return modelMapper.map(doctorRepository.save(doctor), DoctorResponseDto.class);
    }

    //Delete doctor
    @Transactional
    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with ID: " + id));

        doctorRepository.delete(doctor);
        // Optionally remove DOCTOR role from user if needed:
        // doctor.getUser().getRoles().remove(RoleType.DOCTOR);
    }

    public List<DoctorResponseDto> findDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecializationIgnoreCase(specialization)
                .stream()
                .map(this::mapToDoctorResponseDto)
                .toList();
    }
    private DoctorResponseDto mapToDoctorResponseDto(Doctor doctor) {
        return new DoctorResponseDto(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getExperience(),
                doctor.getEmail()
        );
    }

    @Transactional
    public void createDepartment(CreateDepartmentRequestDto request) {
        Doctor headDoctor = null;
        if (request.getHeadDoctorId() != null) {
            headDoctor = doctorRepository.findById(request.getHeadDoctorId())
                    .orElseThrow(() -> new RuntimeException("Head doctor not found"));
        }
        
        Department department = new Department();
        department.setName(request.getName());
        department.setHeadDoctor(headDoctor);
        departmentRepository.save(department);
    }

    @Transactional
    public void addDoctorToDepartment(Long departmentId, Long doctorId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        
        department.getDoctors().add(doctor);
        departmentRepository.save(department);
    }
}
