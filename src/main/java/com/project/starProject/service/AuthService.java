package com.project.starProject.service;

import com.project.starProject.dto.LoginRequest;
import com.project.starProject.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    String login(LoginRequest request);

}