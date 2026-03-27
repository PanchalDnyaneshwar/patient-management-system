package com.dmp.patientservice.mapper;

import com.dmp.patientservice.dto.PatientRequestDto;
import com.dmp.patientservice.dto.PatientResponseDto;
import com.dmp.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
    private PatientMapper() {
    }

    public static PatientResponseDto toDto(Patient patient) {
        PatientResponseDto dto = new PatientResponseDto();
        dto.setName(patient.getName());
        dto.setId(patient.getId().toString());
        dto.setAddress(patient.getAddress());
        dto.setEmail(patient.getEmail());
        dto.setDateOfBirth(patient.getDateOfBirth().toString());
        dto.setRegistrationDate(
                patient.getRegistrationDate() != null ? patient.getRegistrationDate().toString() : null
        );
        return dto;
    }

    public static Patient toEntity(PatientRequestDto dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setAddress(dto.getAddress());
        patient.setEmail(dto.getEmail());
        patient.setDateOfBirth(parseDate(dto.getDateOfBirth()));
        patient.setRegistrationDate(parseDate(dto.getRegistrationDate()));

        return patient;
    }

    public static void updateEntity(Patient patient, PatientRequestDto dto) {
        patient.setName(dto.getName());
        patient.setAddress(dto.getAddress());
        patient.setEmail(dto.getEmail());
        patient.setDateOfBirth(parseDate(dto.getDateOfBirth()));

        if (dto.getRegistrationDate() != null && !dto.getRegistrationDate().isBlank()) {
            patient.setRegistrationDate(parseDate(dto.getRegistrationDate()));
        }
    }

    private static LocalDate parseDate(String value) {
        return value == null || value.isBlank() ? null : LocalDate.parse(value);
    }
}
