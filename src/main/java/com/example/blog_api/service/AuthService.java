package com.example.blog_api.service;

import com.example.blog_api.dto.request.LoginRequest;
import com.example.blog_api.dto.response.LoginResponse;
import com.example.blog_api.entity.User;
import com.example.blog_api.repository.UserRepository;
import com.example.blog_api.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public LoginResponse login(LoginRequest request) {

        User user = userRepository
                .findByUsernameOrEmail(request.getUsername(), request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }

        String token = jwtService.generateToken(
                user.getUsername(),
                user.getRole().getName()
        );

        return new LoginResponse(token);
    }
}