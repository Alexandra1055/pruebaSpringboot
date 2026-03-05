package org.example.apiexam.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.apiexam.dto.LoginRequest;
import org.example.apiexam.dto.LoginResponse;
import org.example.apiexam.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request.username(), request.password());
        return new LoginResponse(token);
    }
}
