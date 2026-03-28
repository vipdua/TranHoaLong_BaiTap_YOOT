package com.example.blog_api.controller;

import com.example.blog_api.dto.request.LoginRequest;
import com.example.blog_api.dto.request.RegisterRequest;
import com.example.blog_api.dto.response.LoginResponse;
import com.example.blog_api.dto.response.RegisterResponse;
import com.example.blog_api.entity.*;
import com.example.blog_api.service.AuthService;
import com.example.blog_api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthController(AuthService authService,
                          UserService userService,
                          BCryptPasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    // LOGIN
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {

        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setStatus(UserStatus.ACTIVE);

        Role role = userService.findRoleByName("USER");
        user.setRole(role);

        User saved = userService.save(user);

        return ResponseEntity.ok(
                RegisterResponse.builder()
                        .id(saved.getId())
                        .username(saved.getUsername())
                        .email(saved.getEmail())
                        .build()
        );
    }
}