package com.example.vicoba.dto;

import lombok.Data;

@Data
public class AuthResponse {
    private Long id;
    private String name;
    private String phone;
    private String role;
    private String token;
}