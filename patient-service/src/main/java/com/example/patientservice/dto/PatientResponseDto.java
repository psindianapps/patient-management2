package com.example.patientservice.dto;

import com.example.patientservice.model.Patient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientResponseDto {
    private String id;
    private String name;
    private String email;
    private String address;
    private String dateOfBirth;

    public PatientResponseDto(Patient patient) {
        this.id = patient.getId().toString();
        this.name = patient.getName();
        this.email = patient.getEmail();
        this.address = patient.getAddress();
        this.dateOfBirth = patient.getDateOfBirth().toString();
    }
}
