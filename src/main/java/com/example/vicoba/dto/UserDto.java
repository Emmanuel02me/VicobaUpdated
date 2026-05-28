package com.example.vicoba.dto;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String name;
    private String phone;
    private String role;
    // no password, no createdAt (optional)
}