package com.hms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.hms.dto.Roles;
import com.hms.dto.UserDto;

import reactor.core.publisher.Mono;

@Service
public class ApiService {

	@Autowired
	private WebClient.Builder webClient;

	public Mono<Long> addProfile(UserDto userDto) {

		if (userDto.getRoles().equals(Roles.DOCTOR)) {
			return webClient.build().post().uri("http://localhost:8082/profile/doctor/add").bodyValue(userDto)
					.retrieve().bodyToMono(Long.class);
		} else if (userDto.getRoles().equals(Roles.PATIENT)) {
			return webClient.build().post().uri("http://localhost:8082/profile/patient/add").bodyValue(userDto)
					.retrieve().bodyToMono(Long.class);
		}
		return null;
	}

}
