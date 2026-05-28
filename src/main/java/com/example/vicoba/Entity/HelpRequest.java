package com.example.vicoba.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "help_requests")
public class HelpRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Member requesting help
    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    private String title; // e.g. Medical, Funeral, School fees

    private String description;

    private Double requestedAmount;

    private Double approvedAmount;

    private String type;
    // LOAN or SUPPORT

    private String status;
    // PENDING, APPROVED, REJECTED

    private LocalDateTime requestDate;

    private LocalDateTime decisionDate;
}