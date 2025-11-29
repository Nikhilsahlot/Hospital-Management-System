package com.nikhil.project.hospitalManagement.controller;
import com.nikhil.project.hospitalManagement.dto.AppointmentResponseDto;
import com.nikhil.project.hospitalManagement.dto.CreateAppointmentRequestDto;
import com.nikhil.project.hospitalManagement.dto.CreatePatientRequestDto;
import com.nikhil.project.hospitalManagement.dto.PatientResponseDto;
import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.repository.UserRepository;
import com.nikhil.project.hospitalManagement.service.AppointmentService;
import com.nikhil.project.hospitalManagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;
    private final UserRepository userRepository; // Add this

    @PreAuthorize("hasRole('PATIENT')")
    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(
            @RequestBody CreateAppointmentRequestDto createAppointmentRequestDto) {

        System.out.println("Received DTO: " + createAppointmentRequestDto);

        try {
            // Get the logged-in username from Spring Security
            String username = SecurityContextHolder.getContext().getAuthentication().getName();

            // Fetch your User entity from DB
            User userEntity = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(appointmentService.createNewAppointment(userEntity.getId(), createAppointmentRequestDto));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PreAuthorize("hasRole('PATIENT')")
    @PostMapping("/profile")
    public ResponseEntity<PatientResponseDto> createPatientProfile(@RequestBody CreatePatientRequestDto request) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            User userEntity = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            PatientResponseDto patient = patientService.createPatient(userEntity, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(patient);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PreAuthorize("hasRole('PATIENT')")
    @GetMapping("/profile")
    public ResponseEntity<PatientResponseDto> getPatientProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        PatientResponseDto patient = patientService.getPatientByUserId(userEntity.getId());
        return ResponseEntity.ok(patient);
    }

}
