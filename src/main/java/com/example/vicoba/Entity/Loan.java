// Loan.java
package com.example.vicoba.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Change to reference User directly
    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private User member;

    private Double amount;
    private Double interestRate;
    private Double totalAmount;
    private LocalDate issuedDate;
    private LocalDate dueDate;

    private String createdBy; // "ADMIN" or "MEMBER"
    private String status; // PENDING, APPROVED, PAID, DEFAULTED

    // Helper getter for JSON serialisation (to avoid exposing entire User object)
    public Long getMemberId() {
        return member != null ? member.getId() : null;
    }
}