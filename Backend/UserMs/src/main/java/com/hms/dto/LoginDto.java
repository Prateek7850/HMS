package com.hms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginDto {
           
	@NotBlank(message="Email is mandatory")
	@Email(message="Enter correct email")
	public String email;
	@NotBlank(message="Password is mandatory")
	public String password;
	
	
	
	public LoginDto() {
		super();
	}
	public LoginDto(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
  
}
