package com.hms.profileMs.service;

import org.springframework.stereotype.Service;

import com.hms.profileMs.dto.DoctorDto;
import com.hms.profileMs.exception.HmsException;

@Service
public interface DoctorService {
       
	public Long addDoctor(DoctorDto doctor) throws HmsException;
	public DoctorDto getDoctorById(Long id) throws HmsException;
	
}
