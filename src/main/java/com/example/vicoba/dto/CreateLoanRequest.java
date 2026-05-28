package com.example.vicoba.dto;

import lombok.Data;

@Data
public class CreateLoanRequest {
    private Long memberId; // used when admin creates for a member
    private Double amount;
    private Double interestRate;
}