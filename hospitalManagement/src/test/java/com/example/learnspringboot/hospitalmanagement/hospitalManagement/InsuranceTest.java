package com.example.learnspringboot.hospitalmanagement.hospitalManagement;

import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Appointment;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Insurance;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Patient;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.service.AppointmentService;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 21))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

        var newPatient = insuranceService.disassociateInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);
    }

    @Test
    public void testCreateAppointment() {
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025, 12, 23, 14, 0, 0))
                .reason("General Health Checkup")
                .build();

//        Appointment newAppointment = appointmentService.createNewAppointment(appointment, 1L, 2L);
//        System.out.println(newAppointment);
//
//        var updatedAppointment = appointmentService.reAssignAppointmentToAnotherDoctor(appointment.getId(), 3L);
//        System.out.println(updatedAppointment);
    }
}
