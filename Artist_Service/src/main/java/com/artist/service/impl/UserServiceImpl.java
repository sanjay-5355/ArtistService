package com.artist.service.impl;

import org.springframework.stereotype.Service;

import com.artist.dto.request.LoginRequest;
import com.artist.dto.request.RegisterRequest;
import com.artist.model.User;
import com.artist.repository.UserRepository;
import com.artist.service.UserService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

	private final UserRepository userRepo;
	
	@Override
	public void insertUser(RegisterRequest request) {
		log.info("User is requested for registeration with email {}", request.getEmail());
		
		if(userRepo.findByEmail(request.getEmail()).isPresent()) {
			log.error("Email already exists!!!");
			throw new RuntimeException("Email already exists!!!!");
		}
		
		User user = User.builder()
				.fullName(request.getFullName())
				.email(request.getEmail())
				.password(request.getPassword())
				.role(request.getRole())
				.bio(request.getBio())
				.build();
		
		userRepo.save(user);
		
		log.info("User successfully saved of email {}", request.getEmail());
	}

	@Override
	public String loginUser(LoginRequest request) {
		return null;
	}

}
