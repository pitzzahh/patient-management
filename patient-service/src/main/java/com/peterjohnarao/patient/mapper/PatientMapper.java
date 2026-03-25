package com.peterjohnarao.patient.mapper;

import com.peterjohnarao.patient.dto.PatientRequestDTO;
import com.peterjohnarao.patient.dto.PatientResponseDTO;
import com.peterjohnarao.patient.model.Patient;
import lombok.experimental.UtilityClass;

import java.time.LocalDate;

@UtilityClass
public class PatientMapper {

    /**
     * Maps a {@link Patient} entity to a {@link PatientResponseDTO}.
     *
     * @param patient the patient entity to map
     * @return a {@link PatientResponseDTO} representing the patient, used in service <-> controller communication
     */
    public static PatientResponseDTO toDTO(Patient patient) {
        return new PatientResponseDTO(
                patient.getId().toString(),
                patient.getName(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getDateOfBirth().toString()
        );
    }

    public static Patient toEntity(PatientRequestDTO patientRequestDTO) {
        return Patient.builder()
                .name(patientRequestDTO.name())
                .email(patientRequestDTO.email())
                .address(patientRequestDTO.address())
                .dateOfBirth(LocalDate.parse(patientRequestDTO.dateOfBirth()))
                .registrationDate(LocalDate.parse(patientRequestDTO.registrationDate()))
                .build();
    }
}
