package com.dmp.patientservice.service;

import com.dmp.patientservice.dto.PatientRequestDto;
import com.dmp.patientservice.dto.PatientResponseDto;
import com.dmp.patientservice.exception.EmailAlreadyExistsException;
import com.dmp.patientservice.exception.PatientNotFoundException;
import com.dmp.patientservice.mapper.PatientMapper;
import com.dmp.patientservice.model.Patient;
import com.dmp.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDto> getPatients() {
        List<Patient> patients = patientRepository.findAll();
        return patients.stream()
                .map(PatientMapper::toDto)
                .toList();
    }

    public PatientResponseDto createPatient(PatientRequestDto patient) {
        if (patientRepository.existsByEmail(patient.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "A patient with this email already exists: " + patient.getEmail()
            );
        }

        Patient newPatient = patientRepository.save(PatientMapper.toEntity(patient));
        return PatientMapper.toDto(newPatient);
    }

    public PatientResponseDto getPatient(UUID id) {
        Patient patient = findPatientById(id);
        return PatientMapper.toDto(patient);
    }

    public PatientResponseDto updatePatient(UUID id, PatientRequestDto patient) {
        Patient existingPatient = findPatientById(id);

        if (patientRepository.existsByEmailAndIdNot(patient.getEmail(), id)) {
            throw new EmailAlreadyExistsException(
                    "A patient with this email already exists: " + patient.getEmail()
            );
        }

        PatientMapper.updateEntity(existingPatient, patient);
        Patient updatedPatient = patientRepository.save(existingPatient);
        return PatientMapper.toDto(updatedPatient);
    }

    public void deletePatient(UUID id) {
        Patient patient = findPatientById(id);
        patientRepository.delete(patient);
    }

    private Patient findPatientById(UUID id) {
        return patientRepository.findById(id).orElseThrow(
                () -> new PatientNotFoundException("Patient not found with id: " + id)
        );
    }
}
