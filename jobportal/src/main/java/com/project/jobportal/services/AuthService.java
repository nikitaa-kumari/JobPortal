package com.project.jobportal.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.jobportal.dto.LoginRequest;
import com.project.jobportal.dto.LoginResponse;
import com.project.jobportal.dto.RegisterRequest;
import com.project.jobportal.entities.User;
import com.project.jobportal.enums.Role;
import com.project.jobportal.repository.UserRepository;
import com.project.jobportal.security.CustomUserDetailsService;
import com.project.jobportal.security.JwtService;

@Service
public class AuthService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
private final AuthenticationManager authenticationManager;
private final JwtService jwtService;
private final CustomUserDetailsService userDetailsService;
   public AuthService(UserRepository userRepository,
                   PasswordEncoder passwordEncoder,
                   AuthenticationManager authenticationManager,
                   JwtService jwtService,
                   CustomUserDetailsService userDetailsService) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
    this.userDetailsService = userDetailsService;
}
    
    public String register(RegisterRequest request){
        
         // Email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        // Phone already exists
        if (userRepository.existsByPhone(request.getPhone())) {
            return "Phone number already exists";
        }

         User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

         // Encrypt password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(request.getRole());

        userRepository.save(user);

        return "Registration Successful";
    }


   public LoginResponse login(LoginRequest request) {

    authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()
            )
    );

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

    UserDetails userDetails =
            userDetailsService.loadUserByUsername(request.getEmail());

    String token = jwtService.generateToken(userDetails);

    return new LoginResponse(
            "Login Successful",
            token,
            user.getRole().name()
    );
}
 
    
}
