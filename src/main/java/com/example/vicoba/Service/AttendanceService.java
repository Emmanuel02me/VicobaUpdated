package com.example.vicoba.Service;

import com.example.vicoba.Entity.Attendance;
import com.example.vicoba.Repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAll() {
        return attendanceRepository.findAll();
    }

    public List<Attendance> getByMeeting(Long meetingId) {
        return attendanceRepository.findByMeetingId(meetingId);
    }

    public List<Attendance> getByMember(Long memberId) {
        return attendanceRepository.findByMemberId(memberId);
    }
}