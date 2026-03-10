package com.moodboard.moodboard_backend.service;

import com.moodboard.moodboard_backend.model.User;
import com.moodboard.moodboard_backend.Repository.UserRepository;
import com.moodboard.moodboard_backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    public String register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already exists!";
        }
        if (userRepository.existsByUsername(user.getUsername())) {
            return "Username already exists!";
        }
        userRepository.save(user);
        return "User registered successfully!";
    }

    // LOGIN - now returns token!
    public Map<String, Object> login(String email,
                                     String password) {
        Map<String, Object> response = new HashMap<>();

        var user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            response.put("message", "Email not found!");
            return response;
        }

        if (!user.get().getPassword().equals(password)) {
            response.put("message", "Wrong password!");
            return response;
        }

        // Generate JWT token
        String token = jwtUtil
                .generateToken(user.get().getUsername());

        response.put("message", "Login successful!");
        response.put("token", token);
        response.put("userId", user.get().getId());
        response.put("username", user.get().getUsername());
        return response;
    }
}