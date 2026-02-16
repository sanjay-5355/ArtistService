package com.artist.dto.request;

import com.artist.model.constant.Role;

import lombok.Data;

@Data
public class RegisterRequest {
	
    private String fullName;
    
    private String email;
    
    private String password;
    
    private Role role;
    
    private String bio;
	
}
