package com.peterjohnarao.patient.service;

import com.peterjohnarao.patient.dto.PatientRequestDTO;
import com.peterjohnarao.patient.dto.PatientResponseDTO;
import com.peterjohnarao.patient.exception.EmailAlreadyExistException;
import com.peterjohnarao.patient.exception.PatientNotFoundException;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public interface PatientService {

    /**
     * Retrieves a list of all patients.
     *
     * @return a list of {@link PatientResponseDTO} representing all patients
     */
    List<PatientResponseDTO> getPatients();

    void createPatient(PatientRequestDTO patientRequestDTO) throws EmailAlreadyExistException;

    void updatePatient(PatientRequestDTO patientRequestDTO, @NotNull(message = "id cannot be null") UUID id) throws PatientNotFoundException, EmailAlreadyExistException;

    void deletePatient(@NotNull(message = "id cannot be null") UUID id);
}
