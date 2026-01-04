package com.example.learnspringboot.hospitalmanagement.hospitalManagement;

import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.Patient;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository.PatientRepository;
import com.example.learnspringboot.hospitalmanagement.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionalMethod() {
        //Patient patent = patientRepository.findByName("Navya Singh");
        // List<Patient> patientList = patientRepository.findByNameOrEmail("Rahul Kumar", "navya833@gmail.com");
        // List<Patient> patientList = patientRepository.findByGender("Female");
//        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1998, 1, 1));
//        for(Patient p : patientList) {
//            System.out.println(p);
//        }

//        List<Object[]> genderList = patientRepository.groupByGender();
//        for(Object[] objects: genderList) {
//            System.out.println(objects[0] + " " + objects[1]);
//        }

//        List<Patient> patientList = patientRepository.findAllPatient();
//        for(Patient patient : patientList) {
//            System.out.println(patient);
//        }

       // patientRepository.updateNameWithId("Subham Kumar", 2L);
    }
}
