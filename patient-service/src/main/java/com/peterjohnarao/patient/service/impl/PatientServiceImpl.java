package com.peterjohnarao.patient.service.impl;

import com.peterjohnarao.patient.dto.PatientRequestDTO;
import com.peterjohnarao.patient.dto.PatientResponseDTO;
import com.peterjohnarao.patient.exception.EmailAlreadyExistException;
import com.peterjohnarao.patient.exception.PatientNotFoundException;
import com.peterjohnarao.patient.mapper.PatientMapper;
import com.peterjohnarao.patient.repository.PatientRepository;
import com.peterjohnarao.patient.service.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public List<PatientResponseDTO> getPatients() {
        return patientRepository.findAll()
                .stream()
                .map(PatientMapper::toDTO)
                .toList();
    }

    @Override
    public void createPatient(PatientRequestDTO patientRequestDTO) throws EmailAlreadyExistException {
        if (patientRepository.existsByEmail(patientRequestDTO.email()))
            throw new EmailAlreadyExistException("A patient with this email %s already exists".formatted(patientRequestDTO.email()));

        patientRepository.save(PatientMapper.toEntity(patientRequestDTO));
    }

    @Override
    public void updatePatient(PatientRequestDTO patientRequestDTO, UUID id) throws PatientNotFoundException, EmailAlreadyExistException {
        var patient = patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient with id %s does not exist".formatted(id)));

        if (patientRepository.existsByEmailAndIdNot(patientRequestDTO.email(), id))
            throw new EmailAlreadyExistException("A patient with this email %s already exists".formatted(patientRequestDTO.email()));

        patient.setEmail(patientRequestDTO.email());
        patient.setAddress(patientRequestDTO.address());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.dateOfBirth()));
        patientRepository.save(patient);
    }

    @Override
    public void deletePatient(UUID id) {
        patientRepository.deleteById(id);
    }

}
