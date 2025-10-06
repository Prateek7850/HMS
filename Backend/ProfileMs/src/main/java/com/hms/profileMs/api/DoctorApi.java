package com.hms.profileMs.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hms.profileMs.dto.DoctorDto;
import com.hms.profileMs.exception.HmsException;
import com.hms.profileMs.service.DoctorService;

@RestController
@RequestMapping("/profile/doctor")
public class DoctorApi {
        
	@Autowired
	private DoctorService doctorService;
	
	@PostMapping("/add")
	public ResponseEntity<Long> saveDoctor(@RequestBody DoctorDto doctor) throws HmsException{
		      Long id =  doctorService.addDoctor(doctor);
		return new ResponseEntity<Long>(id,HttpStatus.CREATED);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<DoctorDto> getDoctor(@PathVariable Long id) throws HmsException{
		DoctorDto doctor = doctorService.getDoctorById(id);
		return new ResponseEntity<DoctorDto>(doctor,HttpStatus.OK);
	} 
}
