package com.example.javaapi.controller;

import com.example.javaapi.service.AuthService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(path = "/register", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<Map<String, String>> register(@RequestParam String email, @RequestParam String password) {
        String message = authService.register(email, password);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @PostMapping(path = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<Map<String, String>> login(@RequestParam String email, @RequestParam String password) {
        String message = authService.login(email, password);
        return ResponseEntity.ok(Map.of("message", message));
    }
}
