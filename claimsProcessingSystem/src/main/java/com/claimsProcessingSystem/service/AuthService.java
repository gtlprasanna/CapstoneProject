package com.claimsProcessingSystem.service;

import com.claimsProcessingSystem.dto.LoginRequest;
import com.claimsProcessingSystem.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    String login(LoginRequest request);

}
