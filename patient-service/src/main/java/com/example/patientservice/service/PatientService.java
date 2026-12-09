package com.example.patientservice.service;

import com.example.patientservice.dto.PatientRequestDto;
import com.example.patientservice.dto.PatientResponseDto;
import com.example.patientservice.exception.EmailAlreadyExistsException;
import com.example.patientservice.model.Patient;
import com.example.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {

    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public  List<PatientResponseDto> getPatients () {
        List<Patient> patients = patientRepository.findAll();

        return  patients.stream().map(PatientResponseDto::new).toList();
    }

    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto) {
        System.out.println(patientRequestDto.getEmail());
        if(patientRepository.existsByEmail(patientRequestDto.getEmail())) {
            System.out.println("Email already exists");
            throw new EmailAlreadyExistsException(patientRequestDto.getEmail() + " already exists");
        }
        System.out.println("Creating a new patient with email: " + patientRequestDto.getEmail());

        Patient patient = new Patient();
        patient.setName(patientRequestDto.getName());
        patient.setEmail(patientRequestDto.getEmail());
        patient.setAddress(patientRequestDto.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientRequestDto.getRegisteredDate()));
        Patient savedPatient =  patientRepository.save(patient);
        return new PatientResponseDto(savedPatient);
    }
}
