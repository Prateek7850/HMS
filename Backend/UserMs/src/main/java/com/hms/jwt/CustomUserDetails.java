package com.hms.jwt;

//For sending the data to frontend by doing a type casting of userdetails

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.hms.dto.Roles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CustomUserDetails implements UserDetails {
   
	 private Long id;
	 private String name;
	 private String email;
	 private String pasword;
	 private Roles role;
	 private String username;
	 private Collection<? extends GrantedAuthority> authorities;

	 
	 public CustomUserDetails(Long id, String name, String email, String pasword, Roles role, String username,
			Collection<? extends GrantedAuthority> authorities) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.pasword = pasword;
		this.role = role;
		this.username = username;
		this.authorities = authorities;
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



	 public String getPasword() {
		 return pasword;
	 }



	 public void setPasword(String pasword) {
		 this.pasword = pasword;
	 }



	 public Roles getRole() {
		 return role;
	 }



	 public void setRole(Roles role) {
		 this.role = role;
	 }



	 public void setUsername(String username) {
		 this.username = username;
	 }



	 public void setAuthorities(Collection<? extends GrantedAuthority> authorities) {
		 this.authorities = authorities;
	 }



	 @Override
	 public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return this.authorities;
	 }
	 @Override
	 public String getPassword() {
		// TODO Auto-generated method stub
		return this.pasword;
	 }
	 @Override
	 public String getUsername() {
		// TODO Auto-generated method stub
		return this.username;
	 }
	 

}
