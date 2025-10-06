package com.hms.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.dto.LoginDto;
import com.hms.dto.ResponseDto;
import com.hms.dto.UserDto;
import com.hms.exception.HmsException;
import com.hms.jwt.JwtUtility;
import com.hms.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/user")
@CrossOrigin
public class UserApi {

	@Autowired
	public UserService userService;
	
	@Autowired
	private UserDetailsService userDetailService;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JwtUtility jwtUtil;
	
	@PostMapping("/register")
	public ResponseEntity<ResponseDto> registerUser(@RequestBody @Valid UserDto user, HttpServletRequest request) throws HmsException{	   
		userService.registerUser(user);    
		return new ResponseEntity<>(new ResponseDto("Account created"), HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody @Valid LoginDto loginDto) throws HmsException{
		
	             try {
	            	 authManager.authenticate(
	            			  new UsernamePasswordAuthenticationToken(loginDto.getEmail(),loginDto.getPassword())
	            			 );
	            	 
	             }	catch(AuthenticationException e) {
	            	  throw new HmsException("INVALID_CREDENTIALS");
	             }
	             final UserDetails userDetails = userDetailService.loadUserByUsername(loginDto.getEmail());
	             final String jwtToken = jwtUtil.generateToken(userDetails);
	             return new ResponseEntity<>(jwtToken,HttpStatus.OK);
	}
	
	
	@GetMapping("/test")
	public ResponseEntity<String> test (){
		return new ResponseEntity<>("Test",HttpStatus.OK);
	}
	
}
