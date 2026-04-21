package com.example.javaapi.service;

import com.example.javaapi.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

@Service
public class AuthService {
    private static final Pattern PASSWORD_POLICY = Pattern.compile(
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[\\p{Punct}]).{10,}$"
    );

    private final Map<String, User> users = new ConcurrentHashMap<>();

    public String register(String email, String password) {
        validateRequiredFields(email, password);
        if (!PASSWORD_POLICY.matcher(password).matches()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Password must be at least 10 characters and include uppercase, lowercase, number, and punctuation.");
        }

        User newUser = new User(email, password);
        User existing = users.putIfAbsent(email, newUser);
        if (existing != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is duplicate.");
        }
        return "User registered successfully.";
    }

    public String login(String email, String password) {
        validateRequiredFields(email, password);
        User user = users.get(email);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Email not exist.");
        }
        if (!user.password().equals(password)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Password not match.");
        }
        return "Login successful";
    }

    private void validateRequiredFields(String email, String password) {
        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email and password are required.");
        }
    }
}
