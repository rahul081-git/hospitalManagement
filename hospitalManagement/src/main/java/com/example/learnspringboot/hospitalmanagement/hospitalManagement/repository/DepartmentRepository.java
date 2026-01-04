package com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository;

import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}