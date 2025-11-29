package com.nikhil.project.hospitalManagement.controller;

import com.nikhil.project.hospitalManagement.dto.DoctorResponseDto;
import com.nikhil.project.hospitalManagement.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class HospitalController {

    private final DoctorService doctorService;

    @GetMapping("/info")
    public ResponseEntity<String> getHospitalInfo() {
        return ResponseEntity.ok("Welcome to XYZ Hospital. We provide 24/7 emergency services.");
    }

    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(doctorService.getAllDoctors(pageNumber, pageSize));
    }

    @GetMapping("/doctors/{id}")
    public ResponseEntity<DoctorResponseDto> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @GetMapping("/doctors/search")
    public ResponseEntity<List<DoctorResponseDto>> searchDoctorsBySpecialization(
            @RequestParam String specialization) {
        return ResponseEntity.ok(doctorService.findDoctorsBySpecialization(specialization));
    }

}
