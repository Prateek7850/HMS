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

import com.hms.profileMs.dto.PatientDto;
import com.hms.profileMs.exception.HmsException;
import com.hms.profileMs.service.PatientService;
import com.hms.profileMs.service.PatientServiceImpli;

@RestController
@RequestMapping("profile/patient")
public class PatientAPI {
               
    @Autowired
    private PatientService serviceImpli;
    
   @PostMapping("/add")
   public ResponseEntity<Long> addPatient(@RequestBody PatientDto patient) throws HmsException{
	   Long id = serviceImpli.addPatient(patient);
	   return new ResponseEntity<Long>(id,HttpStatus.CREATED);
   }
   
   @GetMapping("/get/{id}")
   public ResponseEntity<PatientDto> getPatient(@PathVariable Long id) throws HmsException{
	   PatientDto patient = serviceImpli.getPatientById(id);
	   return new ResponseEntity<PatientDto>(patient,HttpStatus.OK);
   }
}
