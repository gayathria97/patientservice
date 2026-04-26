package com.PatientService.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

//import com.PatientService.dto.PatientDto;
import com.PatientService.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long>{

	
	@Query(value ="""
	        SELECT * FROM patients
	        WHERE (:minAge IS NULL OR age >= :minAge)
	        AND (:maxAge IS NULL OR age <= :maxAge)
	        AND (:gender IS NULL OR gender = :gender)
	        AND (:city IS NULL OR address LIKE %:city%)
	        AND (:name IS NULL OR first_name LIKE %:name%)
	        """, nativeQuery = true)
	
    List<Patient> findPatientsByMultipleCriteria(
            @Param("minAge") int minAge,
            @Param("maxAge") int maxAge,
            @Param("gender") String gender,
            @Param("city") String city,
            @Param("name") String name);
}
