package com.example.vicoba.Repository;


import com.example.vicoba.Entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByMeetingId(Long meetingId);

    List<Attendance> findByMemberId(Long memberId);
}