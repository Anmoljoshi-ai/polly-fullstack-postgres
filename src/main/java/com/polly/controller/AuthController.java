package com.polly.controller;

import com.polly.model.User;
import com.polly.repository.UserRepository;
import com.polly.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.jwtUtil = new JwtUtil(System.getenv().getOrDefault("JWT_SECRET", "dev_secret"), Long.parseLong(System.getenv().getOrDefault("JWT_EXP","900000")));
    }

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody User user) {
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) return ResponseEntity.badRequest().build();
        User saved = userRepository.save(user);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        Optional<User> u = userRepository.findByEmail(user.getEmail());
        if (u.isEmpty()) return ResponseEntity.status(401).build();
        String token = jwtUtil.generateToken(u.get().getId().toString());
        return ResponseEntity.ok(token);
    }
}
