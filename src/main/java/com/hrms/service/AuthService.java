package com.hrms.service;

import com.hrms.dto.request.LoginRequest;
import com.hrms.dto.request.SignupRequest;
import com.hrms.dto.response.JwtResponse;

public interface AuthService {
    JwtResponse login(LoginRequest loginRequest);
    void register(SignupRequest signupRequest);
}