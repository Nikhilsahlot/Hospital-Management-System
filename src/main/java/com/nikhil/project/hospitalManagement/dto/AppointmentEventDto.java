package com.nikhil.project.hospitalManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentEventDto {
    private Long appointmentId;
    private Long doctorId;
    private Long patientId;
    private LocalDateTime appointmentTime;
    private String reason;
    private String eventType; // e.g. CREATED, CANCELED, UPDATED
}
