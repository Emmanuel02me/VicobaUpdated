package com.example.vicoba.Controller;

import com.example.vicoba.Entity.User;
import com.example.vicoba.Service.UserService;
import com.example.vicoba.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ---------- Helper to convert entity → DTO ----------
    private UserDto toDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        return dto;
    }

    // ---------- GET ALL USERS (admin only) ----------
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllUsers()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    // ---------- GET USER BY ID ----------
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        return ResponseEntity.ok(toDto(user));
    }

    // ---------- GET USER BY PHONE ----------
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getUserByPhone(@PathVariable String phone) {
        User user = userService.getUserByPhone(phone);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        return ResponseEntity.ok(toDto(user));
    }

    // ---------- CREATE USER (admin manually adds member) ----------
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserDto userDto) {
        // Validate required fields
        if (userDto.getName() == null || userDto.getPhone() == null || userDto.getRole() == null) {
            return ResponseEntity.badRequest().body("Name, phone, and role are required");
        }

        // Check for phone uniqueness
        if (userService.getUserByPhone(userDto.getPhone()) != null) {
            return ResponseEntity.badRequest().body("Phone number already exists");
        }

        // Build new User (password can be set to a default or passed separately)
        User user = new User();
        user.setName(userDto.getName());
        user.setPhone(userDto.getPhone());
        user.setRole(userDto.getRole().toUpperCase());
        // For admin-created users, set a default password (they can change later) or
        // accept a password field
        // You can add a password field in the DTO if needed; here we set a default one.
        user.setPassword(passwordEncoder.encode("changeme")); // temporary password
        user.setCreatedAt(java.time.LocalDateTime.now());

        User saved = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(saved));
    }

    // ---------- UPDATE USER ----------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        User existing = userService.getUserById(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        // Update only allowed fields
        if (userDto.getName() != null) {
            existing.setName(userDto.getName());
        }
        if (userDto.getPhone() != null) {
            // Check uniqueness if phone changes
            if (!existing.getPhone().equals(userDto.getPhone()) &&
                    userService.getUserByPhone(userDto.getPhone()) != null) {
                return ResponseEntity.badRequest().body("Phone number already in use");
            }
            existing.setPhone(userDto.getPhone());
        }
        if (userDto.getRole() != null) {
            existing.setRole(userDto.getRole().toUpperCase());
        }

        User updated = userService.updateUser(existing); // you may need to implement this in service
        return ResponseEntity.ok(toDto(updated));
    }

    // ---------- DELETE USER ----------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}