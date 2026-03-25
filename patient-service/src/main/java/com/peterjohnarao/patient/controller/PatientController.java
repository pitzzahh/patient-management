package com.peterjohnarao.patient.controller;

import com.peterjohnarao.patient.dto.PatientRequestDTO;
import com.peterjohnarao.patient.dto.PatientResponseDTO;
import com.peterjohnarao.patient.dto.validators.CreatePatientValidationGroup;
import com.peterjohnarao.patient.exception.EmailAlreadyExistException;
import com.peterjohnarao.patient.exception.PatientNotFoundException;
import com.peterjohnarao.patient.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.groups.Default;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/api/patient")
@Tag(name = "Patient", description = "API for managing patients")
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    @Operation(summary = "Get Patients")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        return ResponseEntity.ok(patientService.getPatients());
    }

    @PostMapping
    @Operation(summary = "Create a new Patient")
    public ResponseEntity<PatientResponseDTO> createPatient(
            @Validated({Default.class, CreatePatientValidationGroup.class}) @RequestBody PatientRequestDTO patientRequestDTO
    ) throws EmailAlreadyExistException {
        patientService.createPatient(patientRequestDTO);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update patient by id")
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable @NotBlank(message = "id path variable is required") String id,
            @Validated({Default.class}) @RequestBody PatientRequestDTO patientRequestDTO
    ) throws PatientNotFoundException, EmailAlreadyExistException {
        patientService.updatePatient(patientRequestDTO, UUID.fromString(id));
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an existing patient by id")
    public ResponseEntity<Void> deletePatient(@PathVariable @NotBlank(message = "id path variable is required") String id) throws PatientNotFoundException {
        try {
            patientService.deletePatient(UUID.fromString(id));
        } catch (IllegalArgumentException e) {
            log.warn(e.fillInStackTrace().toString());
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.noContent().build();
    }
}
