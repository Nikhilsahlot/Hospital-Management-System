package com.nikhil.project.hospitalManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupResponseDto {
    private Long id;
    private String username;
    private String message;  // e.g. "User created successfully"

    public SignupResponseDto(String message) {
        this.message = message;
    }
}
