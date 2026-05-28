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
@Table(name = "contributions")
public class Contribution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Member who contributed
    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    private Double amount;

    private LocalDate contributionDate;

    // Admin who recorded it
    @ManyToOne
    @JoinColumn(name = "recorded_by")
    private User recordedBy;
}