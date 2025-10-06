package com.hms.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.dto.ResponseDto;
import com.hms.dto.UserDto;
import com.hms.exception.HmsException;
import com.hms.service.UserService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/user")
@CrossOrigin
public class UserApi {

	@Autowired
	public UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<ResponseDto> registerUser(@RequestBody @Valid UserDto user) throws HmsException,MethodArgumentNotValidException{
		   userService.registerUser(user);    
		return new ResponseEntity<>(new ResponseDto("Account created"), HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<UserDto> loginUser(@RequestBody UserDto userDto) throws HmsException{
		return new ResponseEntity<>(userService.loginUser(userDto), HttpStatus.OK);	
	}
	
	
}
