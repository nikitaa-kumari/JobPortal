package com.project.jobportal.dto;

import com.project.jobportal.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    
private String message;
private String token;
private String role;

}
