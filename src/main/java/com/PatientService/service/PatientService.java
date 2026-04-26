package com.PatientService.service;

import java.util.List;

import com.PatientService.dto.PatientDto;
import com.PatientService.entity.Patient;
import com.PatientService.entity.PatientPageResponse;

public interface PatientService {
	PatientDto createPatient(PatientDto patientDto);

    PatientDto getPatientById(Long patientId);

    PatientPageResponse getAllPatients(int pageNo, int pageSize, String sortBy, String sortDir);

    PatientDto updatePatient(Long patientId, PatientDto updatedPatient);

    void deletePatient(Long patientId);

    List<Patient> searchPatients(int minAge, int maxAge, String gender, String city, String name);

}
