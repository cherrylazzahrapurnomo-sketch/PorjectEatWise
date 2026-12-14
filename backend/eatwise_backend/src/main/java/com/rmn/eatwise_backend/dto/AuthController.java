
package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.dto.LoginRequest;
import com.rmn.eatwise_backend.dto.AuthResponse;
import com.rmn.eatwise_backend.entity.User;
import com.rmn.eatwise_backend.repository.UserRepository;
import com.rmn.eatwise_backend.service.JwtService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if (user == null ||
            !passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            return ResponseEntity.status(401)
                    .body("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return ResponseEntity.ok(
            new AuthResponse(
                token,
                "Bearer",
                user.getId(),
                user.getNama(),
                user.getEmail()
            )
        );
    }
}
