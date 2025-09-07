package com.arun.BankingManagement.controller;

import com.arun.BankingManagement.dto.JwtResponse;
import com.arun.BankingManagement.dto.LoginRequest;
import com.arun.BankingManagement.dto.RegisterRequest;
import com.arun.BankingManagement.model.User;
import com.arun.BankingManagement.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    // TODO: Register + Login endpoints
    private final AuthService authService;

    // Constructor injection
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // 1️⃣ Register endpoint
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    // 2️⃣ Login endpoint
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
        User user = authService.login(request);

        // Dummy token for now; will replace with real JWT later
        String token = "DUMMY_TOKEN";

        JwtResponse response = new JwtResponse(
                token,
                user.getEmail(),
                user.getRole().name()
        );
        return ResponseEntity.ok(response);
    }
}
