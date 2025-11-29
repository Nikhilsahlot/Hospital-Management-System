package com.nikhil.project.hospitalManagement.controller;

import com.nikhil.project.hospitalManagement.dto.*;
import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.service.DoctorService;
import com.nikhil.project.hospitalManagement.service.PatientService;
import com.nikhil.project.hospitalManagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final PatientService patientService;
    private final DoctorService doctorService;
    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(patientService.getAllPatients(pageNumber, pageSize));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(userService.getAllUsers(pageNumber, pageSize));
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/onBoardNewDoctor")
    public ResponseEntity<DoctorResponseDto> onBoardNewDoctor(@RequestBody OnboardDoctorRequestDto onboardDoctorRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.onBoardNewDoctor(onboardDoctorRequestDto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(doctorService.getAllDoctors(pageNumber, pageSize));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/doctor-by-id/{id}")
    public ResponseEntity<DoctorResponseDto> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update-doctor/{id}")
    public ResponseEntity<DoctorResponseDto> updateDoctor(
            @PathVariable Long id,
            @RequestBody UpdateDoctorRequestDto updateDoctorRequestDto
    ) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, updateDoctorRequestDto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete-doctor/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/departments")
    public ResponseEntity<String> createDepartment(@RequestBody CreateDepartmentRequestDto request) {
        doctorService.createDepartment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("Department created successfully");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/departments/{departmentId}/doctors/{doctorId}")
    public ResponseEntity<String> addDoctorToDepartment(@PathVariable Long departmentId, @PathVariable Long doctorId) {
        doctorService.addDoctorToDepartment(departmentId, doctorId);
        return ResponseEntity.ok("Doctor added to department successfully");
    }
}
