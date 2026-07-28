package com.poproject.featurerequestbackend.service;

import com.poproject.featurerequestbackend.dto.AuthResponse;
import com.poproject.featurerequestbackend.dto.LoginRequest;
import com.poproject.featurerequestbackend.dto.RegisterRequest;
import com.poproject.featurerequestbackend.exception.BusinessRuleException;
import com.poproject.featurerequestbackend.model.Role;
import com.poproject.featurerequestbackend.model.User;
import com.poproject.featurerequestbackend.repository.UserRepository;
import com.poproject.featurerequestbackend.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BusinessRuleException("Bu e-posta ile zaten bir hesap var");
        }

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setFullName(request.fullName());
        user.setRole(Role.USER);

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(token, user.getEmail(), user.getFullName(), user.getRole());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new BusinessRuleException("E-posta veya şifre hatalı"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new BusinessRuleException("E-posta veya şifre hatalı");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(token, user.getEmail(), user.getFullName(), user.getRole());
    }
}