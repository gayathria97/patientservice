package com.PatientService.mapper;

import com.PatientService.dto.PatientDto;
import com.PatientService.entity.Patient;

public class PatientMapper {
	
	public static PatientDto mapToPatientDto(Patient patient) {
	  return new PatientDto(
			  patient.getId(),
			  patient.getFirstName(),
			  patient.getLastName(),
			  patient.getDateofBirth(),
			  patient.getAge(),
			  patient.getGender(),
			  patient.getEmail(),
			  patient.getPhnumber(),
			  patient.getAddress(),
			  patient.getMedhistory(),
			  patient.getInsuranceid()
			  
			  );
	}
	
	public static Patient mapToPatient(PatientDto patientDto) {
		return new Patient(
				patientDto.getId(),
				patientDto.getFirstName(),
				patientDto.getLastName(),
				patientDto.getDateofBirth(),
				patientDto.getAge(),
				patientDto.getGender(),
				patientDto.getEmail(),
				patientDto.getPhnumber(),
				patientDto.getAddress(),
				patientDto.getMedhistory(),
				patientDto.getInsuranceid()
				
				);
	}

}
