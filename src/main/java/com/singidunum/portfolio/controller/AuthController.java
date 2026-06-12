package com.singidunum.portfolio.controller;

import com.singidunum.portfolio.dto.AuthRequest;
import com.singidunum.portfolio.dto.AuthResponse;
import com.singidunum.portfolio.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        Map<String, String> tokeni = authService.registracija(request);
        return ResponseEntity.ok(new AuthResponse(tokeni.get("token"), tokeni.get("refreshToken")));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        Map<String, String> tokeni = authService.login(request);
        return ResponseEntity.ok(new AuthResponse(tokeni.get("token"), tokeni.get("refreshToken")));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestParam String refreshToken) {
        try {
            Map<String, String> noviTokeni = authService.osveziToken(refreshToken);
            return ResponseEntity.ok(new AuthResponse(noviTokeni.get("token"), noviTokeni.get("refreshToken")));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}