package com.hms.profileMs.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hms.profileMs.entity.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor , Long>{
    
	Optional<Doctor> findByEmail(String email);
	Optional<Doctor> findByLicenceNo(String licenceNo);
}
