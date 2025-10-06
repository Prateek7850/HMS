package com.hms.service;

import com.hms.dto.UserDto;
import com.hms.exception.HmsException;

public interface UserService {
               
	public void registerUser(UserDto userDto) throws HmsException;
	public UserDto loginUser(UserDto userDto) throws HmsException;
	public UserDto getUserById(Long id) throws HmsException;
	public void updateUser(UserDto userDto);
	public UserDto getUser(String email) throws HmsException;
	
}
