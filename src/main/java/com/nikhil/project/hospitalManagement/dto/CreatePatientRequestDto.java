package com.nikhil.project.hospitalManagement.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CreatePatientRequestDto {
    private String name;
    private LocalDate birthDate;
    private String email;
    private String gender;
}