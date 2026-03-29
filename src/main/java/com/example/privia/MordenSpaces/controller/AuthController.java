package com.example.privia.MordenSpaces.controller;

import com.example.privia.MordenSpaces.dto.LoginRequest;
import com.example.privia.MordenSpaces.security.JwtUtil;
import com.example.privia.MordenSpaces.dto.RegisterRequest;
import com.example.privia.MordenSpaces.entity.User;
import com.example.privia.MordenSpaces.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        System.out.println("Username = " + request.getUsername());
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        System.out.println("Username = " + request.getUsername());

        User existingUser = service.login(
                request.getUsername(),
                request.getPassword()
        );

        String token = jwtUtil.generateToken(existingUser.getUsername());

        return ResponseEntity.ok(token);
    }
}