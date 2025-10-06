package com.hms.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.hms.entity.User;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
	//@Pattern(regexp="/^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,15}$/",message="Password should contain atleast 1 uppercase, 1 lowercase, 1 digit and 1 special charector")
	private String password;
	@JsonProperty("role")
	private Roles user_roles;
	private Long profileId;
	
	public UserDto(Long id, String name, String email, String password, Roles user_roles, Long profileId) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.user_roles = user_roles;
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
		return user_roles;
	}
	public void setRoles(Roles role) {
		this.user_roles = user_roles;
	}
	
	public User toEntity() {
		return new User(this.id, this.name, this.email, this.password, this.user_roles, this.profileId);
		
	}
	public UserDto(Long id, @NotBlank(message = "Name is mandatory") String name,
			@NotBlank(message = "Email is mandatory ") @Email(message = "Enter valid email") String email,
			@NotBlank(message = "Password is mandatory") String password, Roles user_roles) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.user_roles = user_roles;
	}
	public Long getProfileId() {
		return profileId;
	}
	public void setProfileId(Long profileId) {
		this.profileId = profileId;
	}

}
