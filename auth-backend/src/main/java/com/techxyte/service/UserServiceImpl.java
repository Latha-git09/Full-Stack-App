package com.techxyte.service;

import com.techxyte.dto.LoginRequestDTO;
import com.techxyte.dto.RegisterRequestDTO;
import com.techxyte.dto.UserResponseDTO;
import com.techxyte.model.User;
import com.techxyte.exception.InvalidCredentialsException;
import com.techxyte.exception.UserAlreadyExistsException;
import com.techxyte.exception.UserNotFoundException;
import com.techxyte.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    
    @Override
    @Transactional
    public UserResponseDTO registerUser(RegisterRequestDTO registerRequest) {
        
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new UserAlreadyExistsException(
                "User already exists with email: " + registerRequest.getEmail()
            );
        }
        
        User user = User.builder()
                .name(registerRequest.getName())
                .email(registerRequest.getEmail())
                .password(registerRequest.getPassword())
                .build();
        
        User savedUser = userRepository.save(user);
        
        return convertToUserResponseDTO(savedUser);
    }
    
    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO loginUser(LoginRequestDTO loginRequest) {
        
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UserNotFoundException(
                    "User not found with email: " + loginRequest.getEmail()
                ));
        
        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        
        return convertToUserResponseDTO(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDTO> getAllUsers() {
        // Get all users from database
        List<User> users = userRepository.findAll();
        
        // Convert to DTO list using simple for loop
        List<UserResponseDTO> userDTOList = new ArrayList<>();
        
        for (User user : users) {
            UserResponseDTO dto = convertToUserResponseDTO(user);
            userDTOList.add(dto);
        }
        
        return userDTOList;
    }
    
    private UserResponseDTO convertToUserResponseDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
    }
}