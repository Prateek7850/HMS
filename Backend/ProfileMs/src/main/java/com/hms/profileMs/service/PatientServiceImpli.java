package com.hms.profileMs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.profileMs.dto.PatientDto;
import com.hms.profileMs.exception.HmsException;
import com.hms.profileMs.repository.PatientRepository;

@Service
public class PatientServiceImpli implements PatientService{

	@Autowired
	private PatientRepository patientRepo;
	
	@Override
	public Long addPatient(PatientDto patientDto) throws HmsException {
		    Long id ;
		if(patientDto.getEmail()!=null&&patientRepo.findByEmail(patientDto.getEmail()).isPresent()) {
			throw new HmsException("PATIENT_ALREADY_EXISTS");
		}else if(patientDto.getAadharNo()!=null&&patientRepo.findByAadharNo(patientDto.getAadharNo()).isPresent()) {
			throw new HmsException("PATIENT_ALREADY_EXISTS");
		}else {
				id = patientRepo.save(patientDto.toPatientEntity()).getId();
		}
		return id;
	}

	@Override
	public PatientDto getPatientById(Long id) throws HmsException {
		return  patientRepo.findById(id).orElseThrow(()->new HmsException("PATIENT_NOT_FOUND")).toPatientDto();
	}

}
