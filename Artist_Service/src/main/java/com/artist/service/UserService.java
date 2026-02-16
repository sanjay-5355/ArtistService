package com.artist.service;

import com.artist.dto.request.LoginRequest;
import com.artist.dto.request.RegisterRequest;

public interface UserService {
	
	public void insertUser(RegisterRequest request);
	
	public String loginUser(LoginRequest request);
}
