package com.nikhil.project.hospitalManagement.controller;

import com.nikhil.project.hospitalManagement.dto.AppointmentResponseDto;
import com.nikhil.project.hospitalManagement.dto.DoctorResponseDto;
import com.nikhil.project.hospitalManagement.dto.UpdateDoctorRequestDto;
import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.repository.UserRepository;
import com.nikhil.project.hospitalManagement.service.AppointmentService;
import com.nikhil.project.hospitalManagement.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final AppointmentService appointmentService;
    private final DoctorService doctorService;
    private final UserRepository userRepository; //

    private User getLoggedInUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PreAuthorize("hasRole('DOCTOR')")
    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointmentsOfDoctor() {
        User user = getLoggedInUser();
        return ResponseEntity.ok(appointmentService.getAllAppointmentsOfDoctor(user.getId()));
    }

    @PreAuthorize("hasRole('DOCTOR')")
    @GetMapping("/myProfile")
    public ResponseEntity<DoctorResponseDto> getLoggedInDoctorProfile() {
        User user = getLoggedInUser();
        return ResponseEntity.ok(doctorService.getDoctorById(user.getId()));
    }

    @PreAuthorize("hasRole('DOCTOR')")
    @PutMapping("/updateMe")
    public ResponseEntity<DoctorResponseDto> updateDoctorProfile(@RequestBody UpdateDoctorRequestDto dto) {
        User user = getLoggedInUser();
        return ResponseEntity.ok(doctorService.updateDoctor(user.getId(), dto));
    }
}
