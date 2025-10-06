package com.hms.profileMs.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hms.profileMs.entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long>{ 
     
	Optional<Patient> findByEmail(String email);
	Optional<Patient> findByAadharNo(String aadhar);
}
