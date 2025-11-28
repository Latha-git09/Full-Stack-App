package com.techxyte.controller;

import com.techxyte.dto.ApiResponseDTO;
import com.techxyte.dto.LoginRequestDTO;
import com.techxyte.dto.RegisterRequestDTO;
import com.techxyte.dto.UserResponseDTO;
import com.techxyte.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AuthController {
    
    private final UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponseDTO<UserResponseDTO>> register(
            @Valid @RequestBody RegisterRequestDTO registerRequest) {
        
        UserResponseDTO user = userService.registerUser(registerRequest);
        
        ApiResponseDTO<UserResponseDTO> response = ApiResponseDTO.success(
            "User registered successfully",
            user
        );
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO<UserResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO loginRequest) {
        
        UserResponseDTO user = userService.loginUser(loginRequest);
        
        ApiResponseDTO<UserResponseDTO> response = ApiResponseDTO.success(
            "Login successful",
            user
        );
        
        return ResponseEntity.ok(response);
    }
    
  
    
    
}