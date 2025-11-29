package com.nikhil.project.hospitalManagement.dto;

import lombok.Data;

@Data
public class CreateDepartmentRequestDto {
    private String name;
    private Long headDoctorId;
}