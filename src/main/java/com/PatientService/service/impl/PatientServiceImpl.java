package com.PatientService.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.PatientService.dto.PatientDto;
import com.PatientService.entity.Patient;
import com.PatientService.entity.PatientPageResponse;
import com.PatientService.exception.ResourceNotFoundException;
import com.PatientService.mapper.PatientMapper;
import com.PatientService.repository.PatientRepository;
import com.PatientService.service.PatientService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public PatientDto createPatient(PatientDto patientDto) {
        Patient patient = PatientMapper.mapToPatient(patientDto);
        Patient savedPatient = patientRepository.save(patient);
        return PatientMapper.mapToPatientDto(savedPatient);
    }

    @Override
    public PatientDto getPatientById(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient is not exists with given id : " + patientId));

        return PatientMapper.mapToPatientDto(patient);
    }

    @Override
    public PatientPageResponse getAllPatients(int pageNo, int pageSize, String sortBy, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Patient> patientsPage = patientRepository.findAll(pageable);

        List<PatientDto> content = patientsPage.getContent()
                .stream()
                .map(PatientMapper::mapToPatientDto)
                .collect(Collectors.toList());

        return new PatientPageResponse(
                content,
                patientsPage.getNumber(),
                patientsPage.getSize(),
                patientsPage.getTotalElements(),
                patientsPage.getTotalPages(),
                patientsPage.isLast()
        );
    }

    @Override
    public PatientDto updatePatient(Long patientId, PatientDto updatedPatient) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() ->
                new ResourceNotFoundException("Patient is not exists with given id : " + patientId));

        patient.setFirstName(updatedPatient.getFirstName());
        patient.setDateofBirth(updatedPatient.getDateofBirth());
        patient.setAge(updatedPatient.getAge());
        patient.setLastName(updatedPatient.getLastName());
        patient.setEmail(updatedPatient.getEmail());
        patient.setGender(updatedPatient.getGender());
        patient.setAddress(updatedPatient.getAddress());
        patient.setPhnumber(updatedPatient.getPhnumber());
        patient.setMedhistory(updatedPatient.getMedhistory());
        patient.setInsuranceid(updatedPatient.getInsuranceid());

        Patient updatedPatientObj = patientRepository.save(patient);

        return PatientMapper.mapToPatientDto(updatedPatientObj);
    }

    @Override
    public void deletePatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(
                () -> new ResourceNotFoundException("Patient is not exists with given id : " + patientId));

        patientRepository.deleteById(patientId);
    }

    @Override
    public List<Patient> searchPatients(int minAge, int maxAge, String gender, String city, String name) {
        return patientRepository.findPatientsByMultipleCriteria(minAge, maxAge, gender, city, name);
    }
}