package com.hms.dto;

import com.hms.entity.User;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserDto {
   

	private Long id;
	@NotBlank(message = "Name is mandatory")
	private String name;
	@NotBlank(message="Email is mandatory ")
	@Email(message="Enter valid email")
	private String email;
	@NotBlank(message="Password is mandatory")
	//@Pattern(regexp="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).+$",message="Password should contain atleast 1 uppercase, 1 lowercase, 1 digit and 1 special charector")
	private String password;
	private Roles userRoles;
	public UserDto(Long id, String name, String email, String password, Roles userRoles) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.userRoles = userRoles;
	}
	public UserDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public Roles getRoles() {
		return userRoles;
	}
	public void setRoles(Roles role) {
		this.userRoles = userRoles;
	}
	
	public User toEntity() {
		return new User(this.id, this.name, this.email, this.password, this.userRoles);
		
	}

}
