package com.example.vicoba.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which loan is being paid
    @ManyToOne
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

    private Double amount;

    private LocalDate paymentDate;

    // Who recorded the payment (admin/treasurer)
    @ManyToOne
    @JoinColumn(name = "recorded_by")
    private User recordedBy;
}