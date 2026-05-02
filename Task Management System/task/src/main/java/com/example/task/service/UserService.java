package com.example.task.service;

import com.example.task.dto.UserDTO;
import com.example.task.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO registerUser(UserDTO userDTO);

    UserResponseDTO getUserById(Long id);
}
