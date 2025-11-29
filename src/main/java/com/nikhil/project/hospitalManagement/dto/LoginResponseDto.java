package com.nikhil.project.hospitalManagement.dto;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.nikhil.project.hospitalManagement.entity.type.RoleType;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDto {
    private String message; // e.g. "Login successful"
    private Long userId;
    private Set<RoleType> roles;
}
