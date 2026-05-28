package com.example.vicoba.Repository;


import com.example.vicoba.Entity.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
}