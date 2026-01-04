package com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository;

import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}