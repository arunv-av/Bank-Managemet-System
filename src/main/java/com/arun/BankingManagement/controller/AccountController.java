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
@RequestMapping("/api/accounts")
public class AccountController {
    // TODO: Account CRUD + balance APIs
    private final AuthService authService;

    public AccountController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
        User user = authService.login(request);
        // 🔹 JWT generation will be added later, for now return dummy token
        String token = "DUMMY_TOKEN";

        JwtResponse response = new JwtResponse(
                token,
                user.getEmail(),
                user.getRole().name()
        );
        return ResponseEntity.ok(response);
    }
}
