package com.techxyte.service;

import com.techxyte.dto.LoginRequestDTO;
import com.techxyte.dto.RegisterRequestDTO;
import com.techxyte.dto.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO registerUser(RegisterRequestDTO registerRequest);
    UserResponseDTO loginUser(LoginRequestDTO loginRequest);
    List<UserResponseDTO> getAllUsers();
}