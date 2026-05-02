package com.example.task.service;

import com.example.task.dto.LoginRequest;
import com.example.task.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}