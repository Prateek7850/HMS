package com.hms.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hms.dto.UserDto;
import com.hms.entity.User;
import com.hms.exception.HmsException;
import com.hms.repository.UserRepository;

@Service
@Transactional
public class UserServiceImpl implements UserService {
        
	@Autowired
	private UserRepository userRepo;
    
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private ApiService apiService;
	
	@Override
	public void registerUser(UserDto userDto) throws  HmsException {
	   Optional<User> opt = userRepo.findByEmail(userDto.getEmail());
	  if(opt.isPresent()) {
		  throw new HmsException("USER_ALREADY_EXISTS");
	  }
	  userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
	  Long profileId = apiService.addProfile(userDto).block();
	  System.out.println(profileId);
	  userDto.setProfileId(profileId);
	  userRepo.save(userDto.toEntity());
	}

	@Override
	public UserDto loginUser(UserDto userDto) throws HmsException {
		User user = userRepo.findByEmail(userDto.getEmail()).orElseThrow(()-> new HmsException("USER_NOT_FOUND"));
		if(!passwordEncoder.matches(userDto.getPassword(), user.getPassword())) {
			throw new HmsException("INVALID_PASSWORD");
		}
		user.setPassword(null);
		return user.toDTO();
	}

	@Override
	public UserDto getUserById(Long id) throws HmsException {
		return userRepo.findById(id).orElseThrow(()->new HmsException("USER_NOT_FOUND")).toDTO();
	}

	@Override
	public void updateUser(UserDto userDto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public UserDto getUser(String email) throws HmsException {
	        return userRepo.findByEmail(email).orElseThrow(()->new HmsException("USER_NOT_FOUND")).toDTO();
	}
}
