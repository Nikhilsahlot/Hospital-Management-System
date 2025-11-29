package com.nikhil.project.hospitalManagement.service;

import com.nikhil.project.hospitalManagement.dto.AppointmentResponseDto;
import com.nikhil.project.hospitalManagement.dto.CreateAppointmentRequestDto;
import com.nikhil.project.hospitalManagement.entity.Appointment;
import com.nikhil.project.hospitalManagement.entity.Doctor;
import com.nikhil.project.hospitalManagement.entity.Patient;
import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.repository.AppointmentRepository;
import com.nikhil.project.hospitalManagement.repository.DoctorRepository;
import com.nikhil.project.hospitalManagement.repository.PatientRepository;
import com.nikhil.project.hospitalManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Transactional
    public AppointmentResponseDto createNewAppointment(Long loggedInUserId, CreateAppointmentRequestDto request) {

        // Check if Patient exists, else create full Patient record
        Patient patient = patientRepository.findByUserId(loggedInUserId)
                .orElseGet(() -> {
                    User user = userRepository.findById(loggedInUserId)
                            .orElseThrow(() -> new RuntimeException("User not found: " + loggedInUserId));

                    Patient newPatient = Patient.builder()
                            .user(user)
                            .name(request.getName() != null ? request.getName() : user.getUsername())
                            .email(request.getEmail() != null ? request.getEmail() : user.getUsername() + "@example.com")
                            .birthDate(request.getBirthDate())
                            .gender(request.getGender())
                            .createdAt(LocalDateTime.now())
                            .build();

                    return patientRepository.save(newPatient);
                });

        // Get doctor
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + request.getDoctorId()));

        // Auto-generate appointment time
        LocalDateTime appointmentTime = LocalDateTime.now().plusHours(1); // example: next hour

        // Build and save appointment
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDateTime(appointmentTime);
        appointment.setReason(request.getReason());

        Appointment saved = appointmentRepository.save(appointment);

        // Return response DTO
        return AppointmentResponseDto.builder()
                .appointmentId(saved.getId())
                .patientId(saved.getPatient().getId())
                .doctorId(saved.getDoctor().getId())
                .appointmentDateTime(saved.getAppointmentDateTime())
                .status("CONFIRMED")
                .message("Appointment created successfully")
                .build();
    }



    public List<AppointmentResponseDto> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(a -> AppointmentResponseDto.builder()
                        .appointmentId(a.getId())
                        .patientId(a.getPatient().getId())
                        .doctorId(a.getDoctor().getId())
                        .appointmentDateTime(a.getAppointmentDateTime())
                        .status("CONFIRMED")
                        .message("Fetched successfully")
                        .build())
                .collect(Collectors.toList());
    }

    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctorUserId) {
        Doctor doctor = doctorRepository.findByUserId(doctorUserId)
                .orElseThrow(() -> new RuntimeException("Doctor not found for userId: " + doctorUserId));

        return appointmentRepository.findByDoctor(doctor).stream()
                .map(a -> AppointmentResponseDto.builder()
                        .appointmentId(a.getId())
                        .patientId(a.getPatient().getId())
                        .doctorId(a.getDoctor().getId())
                        .appointmentDateTime(a.getAppointmentDateTime())
                        .status("CONFIRMED")
                        .message("Fetched successfully")
                        .build())
                .collect(Collectors.toList());
    }

    public void cancelAppointment(Long patientUserId, Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (!appointment.getPatient().getUser().getId().equals(patientUserId)) {
            throw new RuntimeException("You can only cancel your own appointments!");
        }

        appointmentRepository.delete(appointment);
    }

    public AppointmentResponseDto getAppointmentById(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        return AppointmentResponseDto.builder()
                .appointmentId(appointment.getId())
                .patientId(appointment.getPatient().getId())
                .doctorId(appointment.getDoctor().getId())
                .appointmentDateTime(appointment.getAppointmentDateTime())
                .status("CONFIRMED")
                .message("Fetched successfully")
                .build();
    }
}
