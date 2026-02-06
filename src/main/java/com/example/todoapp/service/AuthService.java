package com.example.todoapp.service;

import com.example.todoapp.config.JwtService;
import com.example.todoapp.entity.Role;
import com.example.todoapp.entity.User;
import com.example.todoapp.entity.dto.LoginRequest;
import com.example.todoapp.entity.dto.RegisterRequest;
import com.example.todoapp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest registerRequest) {
        String normalizedEmail = registerRequest.getEmail().toLowerCase().trim();

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Email already exists!");
        }

        String passwordHash = passwordEncoder.encode(registerRequest.getPassword());

        userRepository.save(new User(normalizedEmail, passwordHash, Role.USER));
    }

    public String login(LoginRequest loginRequest) {
        String normalizedEmail = loginRequest.getEmail().toLowerCase().trim();

        User user = userRepository.findByEmail(normalizedEmail).orElseThrow(() -> new IllegalArgumentException("Invalid email!"));

        boolean ok = passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash());

        if(!ok) {
            throw new IllegalArgumentException("Invalid password!");
        }

        String role = user.getRole().name();

        return jwtService.generateToken(loginRequest.getEmail(), List.of(role));

    }

    public void disableUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found!"));
        user.setEnabled(false);
        userRepository.save(user);
    }


}
