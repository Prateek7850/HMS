package com.hms.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.hms.dto.Roles;
import com.hms.dto.UserDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
      
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Column(unique=true)
	private String email;
	private String password;
	@JsonProperty("role")
	private Roles user_roles;
	private Long profileId;
	
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(Long id, String name, String email, String password, Roles user_roles, Long profileId) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.user_roles = user_roles;
		this.profileId=profileId;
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
	public void setRoles(Roles user_roles) {
		this.user_roles = user_roles;
	}
	public UserDto toDTO() {
		return new UserDto(this.id, this.name, this.email, this.password, this.user_roles,this.profileId);
		
	}
	public Long getProfileId() {
		return profileId;
	}
	public void setProfileId(Long profileId) {
		this.profileId = profileId;
	}
	public User(Long id, String name, String email, String password, Roles user_roles) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.user_roles = user_roles;
	}
	
}
