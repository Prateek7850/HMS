package com.hms.profileMs.service;

import com.hms.profileMs.dto.PatientDto;
import com.hms.profileMs.entity.Patient;
import com.hms.profileMs.exception.HmsException;

public interface PatientService {
   
	public Long addPatient(PatientDto patient) throws HmsException;
    public PatientDto getPatientById(Long id) throws HmsException;
    
}
