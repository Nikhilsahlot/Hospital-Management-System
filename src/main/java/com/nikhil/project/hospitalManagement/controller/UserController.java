package com.nikhil.project.hospitalManagement.controller;

import com.nikhil.project.hospitalManagement.dto.LoginRequestDto;
import com.nikhil.project.hospitalManagement.dto.LoginResponseDto;
import com.nikhil.project.hospitalManagement.dto.SignUpRequestDto;
import com.nikhil.project.hospitalManagement.dto.SignupResponseDto;
import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignUpRequestDto signUpRequest) {
        // 1. Check if username already exists
        if (userRepository.findByUsername(signUpRequest.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // 2. Save new user with roles provided by client
        User user = User.builder()
                .username(signUpRequest.getUsername())
                .password(passwordEncoder.encode(signUpRequest.getPassword()))
                .roles(signUpRequest.getRoles())
                .build();

        User savedUser = userRepository.save(user);

        // Return full details
        SignupResponseDto response = new SignupResponseDto(
                savedUser.getId(),
                savedUser.getUsername(),
                "User registered successfully!"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/signin")
    public ResponseEntity<LoginResponseDto> signin(@RequestBody LoginRequestDto loginRequest) {
        Optional<User> optionalUser = userRepository.findByUsername(loginRequest.getUsername());

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponseDto("Invalid username or password", null, null));
        }

        User user = optionalUser.get();
        boolean passwordMatches = passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());

        if (!passwordMatches) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponseDto("Invalid username or password", null, null));
        }

        // If credentials match, return user info + roles
        LoginResponseDto response = new LoginResponseDto(
                "Login successful",
                user.getId(),
                user.getRoles()
        );

        return ResponseEntity.ok(response);
    }
}