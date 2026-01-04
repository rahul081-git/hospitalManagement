package com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository;

import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}