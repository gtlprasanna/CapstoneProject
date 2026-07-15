package com.claimsProcessingSystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.claimsProcessingSystem.dto.LoginRequest;
import com.claimsProcessingSystem.dto.RegisterRequest;
import com.claimsProcessingSystem.entity.User;
import com.claimsProcessingSystem.repository.UserRepository;
import com.claimsProcessingSystem.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);

        return "Registration Successful";
    }

    @Override
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {
            return "User not found";
        }

        if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return user.getRole().name()+":"+user.getId();
        }
        System.out.println("user id="+user.getId());
        return "Invalid Password";
    }
}