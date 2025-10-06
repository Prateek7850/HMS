package com.hms.profileMs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.profileMs.dto.DoctorDto;
import com.hms.profileMs.exception.HmsException;
import com.hms.profileMs.repository.DoctorRepository;

@Service
public class DoctorServiceImpli implements DoctorService{
  
	@Autowired
	private DoctorRepository doctorRepo;
	
	@Override
	public Long addDoctor(DoctorDto doctor) throws HmsException {
		Long id ;
		  if(doctor.getEmail()!=null&&doctorRepo.findByEmail(doctor.getEmail()).isPresent()) {
			  throw new HmsException("DOCTOR_ALREADY_EXISTS");
		  }else if(doctor.getLicenceNo()!=null&&doctorRepo.findByLicenceNo(doctor.getLicenceNo()).isPresent()) {
			  throw new HmsException("DOCTOR_ALREADY_EXISTS");
		  }
		  else{
			id =   doctorRepo.save(doctor.toDoctorEntity()).getId();
		  }
		return id;
	}

	@Override
	public DoctorDto getDoctorById(Long id) throws HmsException {
		return  doctorRepo.findById(id).orElseThrow(()->new HmsException("DOCTOR_NOT_FOUND")).toDoctorDto();
	}

}
