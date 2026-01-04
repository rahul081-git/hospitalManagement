package com.example.learnspringboot.hospitalmanagement.hospitalManagement.dto;


import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.type.BloodGroupType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
}