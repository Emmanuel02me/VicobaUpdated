package com.example.vicoba.Entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which meeting
    @ManyToOne
    @JoinColumn(name = "meeting_id", nullable = false)
    private Meeting meeting;

    // Which member
    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    private String status; // PRESENT / ABSENT
}