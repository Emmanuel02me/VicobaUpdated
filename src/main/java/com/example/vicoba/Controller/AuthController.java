package com.example.vicoba.Controller;

import com.example.vicoba.Entity.User;
import com.example.vicoba.Service.UserService;
import com.example.vicoba.dto.AuthResponse;
import com.example.vicoba.dto.LoginRequest;
import com.example.vicoba.dto.RegisterRequest;
import com.example.vicoba.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        User user = userService.getUserByPhone(loginRequest.getPhone());
        if (user == null || !passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getPhone(), user.getRole());

        AuthResponse response = new AuthResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
        response.setToken(token);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        // Client discards token – no server side needed (optional blacklist)
        return ResponseEntity.ok("Logged out");
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not authenticated");
        }
        User user = userService.getUserById(userId);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
        }
        AuthResponse response = new AuthResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
        // token not needed here
        return ResponseEntity.ok(response);
    }

    // Inside AuthController.java
    // In AuthController.java
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        if (userService.getUserByPhone(registerRequest.getPhone()) != null) {
            return ResponseEntity.badRequest().body("Phone number already registered");
        }

        User user = new User();
        user.setName(registerRequest.getName());
        user.setPhone(registerRequest.getPhone());
        user.setRole("MEMBER");
        user.setCreatedAt(LocalDateTime.now());
        // Encode password here
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        User created = userService.createUser(user); // single argument

        Map<String, Object> response = new HashMap<>();
        response.put("id", created.getId());
        response.put("name", created.getName());
        response.put("phone", created.getPhone());
        response.put("role", created.getRole());
        return ResponseEntity.ok(response);
    }
}