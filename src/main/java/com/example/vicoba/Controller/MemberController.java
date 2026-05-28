package com.example.vicoba.Controller;

import com.example.vicoba.Entity.Member;
import com.example.vicoba.Service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    // CREATE MEMBER
    @PostMapping
    public Member createMember(@RequestBody Member member) {
        return memberService.createMember(member);
    }

    // GET ALL MEMBERS
    @GetMapping
    public List<Member> getMembers() {
        return memberService.getAllMembers();
    }
}