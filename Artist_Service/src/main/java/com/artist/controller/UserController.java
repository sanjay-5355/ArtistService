package com.artist.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.artist.dto.request.RegisterRequest;
import com.artist.model.User;
import com.artist.service.UserService;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/user/api")
@AllArgsConstructor
@Slf4j
public class UserController {

	private final UserService userService;
	
	@PostMapping("/")
	public ResponseEntity<?> insertUser(@RequestBody RegisterRequest request) {
		log.info("Request for insert user of email {}", request.getEmail());
		
		userService.insertUser(request);
	
		return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body("User registered successfully with email: " + request.getEmail()); 
	}
	
}
