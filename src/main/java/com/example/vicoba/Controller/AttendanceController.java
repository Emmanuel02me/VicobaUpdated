package com.example.vicoba.Controller;


import com.example.vicoba.Entity.Attendance;
import com.example.vicoba.Service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    // MARK ATTENDANCE
    @PostMapping
    public Attendance markAttendance(@RequestBody Attendance attendance) {
        return attendanceService.saveAttendance(attendance);
    }

    // GET ALL
    @GetMapping
    public List<Attendance> getAll() {
        return attendanceService.getAll();
    }

    // BY MEETING
    @GetMapping("/meeting/{meetingId}")
    public List<Attendance> getByMeeting(@PathVariable Long meetingId) {
        return attendanceService.getByMeeting(meetingId);
    }

    // BY MEMBER
    @GetMapping("/member/{memberId}")
    public List<Attendance> getByMember(@PathVariable Long memberId) {
        return attendanceService.getByMember(memberId);
    }
}