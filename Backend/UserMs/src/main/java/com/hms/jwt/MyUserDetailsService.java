package com.hms.jwt;

import java.util.Collection;

import org.hibernate.service.JavaServiceLoadable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hms.dto.UserDto;
import com.hms.exception.HmsException;
import com.hms.service.UserService;

@Service
public class MyUserDetailsService implements UserDetailsService{
  
	@Autowired
	private UserService userService;
	
	@Override
	public UserDetails loadUserByUsername(String email){
		
		try {
			UserDto dto  =  userService.getUser(email);
		    return new CustomUserDetails(dto.getId(),dto.getName(),dto.getEmail(),dto.getPassword(),dto.getRoles(),dto.getEmail(),null);
		}catch(HmsException e) {
			throw new UsernameNotFoundException("User Not Found");
		}
		
	}

	
	
}
