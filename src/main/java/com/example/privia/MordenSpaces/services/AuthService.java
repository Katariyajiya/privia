package com.example.privia.MordenSpaces.services;

import com.example.privia.MordenSpaces.dto.RegisterRequest;
import com.example.privia.MordenSpaces.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.privia.MordenSpaces.entity.User;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    public User register(RegisterRequest request) {
        User user = new User();
        System.out.println("username from request "+request.getUsername());
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        return repo.save(user);
    }

    public User login(String username, String password) {
        System.out.println("Searching for username: " + username);
        User user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (encoder.matches(password, user.getPassword())) {
            return user;
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}