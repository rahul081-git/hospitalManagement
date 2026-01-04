package com.example.learnspringboot.hospitalmanagement.hospitalManagement.service;

import com.example.learnspringboot.hospitalmanagement.hospitalManagement.dto.AppointmentResponseDto;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.dto.CreateAppointmentRequestDto;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.dto.DoctorResponseDto;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Appointment;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Doctor;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Patient;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository.AppointmentRepository;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository.DoctorRepository;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public AppointmentResponseDto createNewAppointment(CreateAppointmentRequestDto createAppointmentRequestDto) {
        Long doctorId = createAppointmentRequestDto.getDoctorId();
        Long patientId = createAppointmentRequestDto.getPatientId();

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with ID: " + patientId));
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with ID: " + doctorId));
        Appointment appointment = Appointment.builder()
                .reason(createAppointmentRequestDto.getReason())
                .appointmentTime(createAppointmentRequestDto.getAppointmentTime())
                .build();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment); // to maintain consistency

        appointment = appointmentRepository.save(appointment);
        return modelMapper.map(appointment, AppointmentResponseDto.class);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor doesn't exist with id : " + doctorId));

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment doesn't found with id : " + appointmentId));

        appointment.setDoctor(doctor); // this will automatically call the update
        doctor.getAppointments().add(appointment);
        return appointment;
    }

    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        return doctor.getAppointments()
                .stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDto.class))
                .collect(Collectors.toList());
    }
}
