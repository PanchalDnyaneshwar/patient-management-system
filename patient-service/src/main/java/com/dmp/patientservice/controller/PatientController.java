package com.dmp.patientservice.controller;

import com.dmp.patientservice.dto.PatientRequestDto;
import com.dmp.patientservice.dto.PatientResponseDto;
import com.dmp.patientservice.dto.validators.CreatePatientValidatorGroup;
import com.dmp.patientservice.service.PatientService;
import jakarta.validation.groups.Default;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public ResponseEntity<List<PatientResponseDto>> findAll() {
         List<PatientResponseDto> patients = patientService.getPatients();
         return ResponseEntity.ok().body(patients);
    }

    @PostMapping
    public ResponseEntity<PatientResponseDto> createPatient( @Validated({Default.class, CreatePatientValidatorGroup.class})
                @RequestBody PatientRequestDto patientRequestDto) {
        PatientResponseDto patientResponseDto = patientService.createPatient(patientRequestDto);
        return ResponseEntity.ok().body(patientResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDto> findPatientById(@PathVariable UUID id) {
        PatientResponseDto patient = patientService.getPatient(id);
        return ResponseEntity.ok().body(patient);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<PatientResponseDto> updatePatientById(@PathVariable UUID id,
            @Validated({Default.class}) @RequestBody PatientRequestDto patient) {
        PatientResponseDto patient1 = patientService.updatePatient(id, patient);
        return ResponseEntity.ok().body(patient1);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deletePatientById(@PathVariable UUID id) {
      patientService.deletePatient(id);
       return ResponseEntity.noContent().build();
    }

}
