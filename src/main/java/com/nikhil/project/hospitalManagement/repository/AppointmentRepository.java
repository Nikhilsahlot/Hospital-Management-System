package com.nikhil.project.hospitalManagement.repository;

import com.nikhil.project.hospitalManagement.entity.Appointment;
import com.nikhil.project.hospitalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    Optional<Appointment> findById(Long id);

    List<Appointment> findByDoctor(Doctor doctor);
}