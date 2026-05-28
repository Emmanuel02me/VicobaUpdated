package com.example.vicoba.Controller;

import com.example.vicoba.Entity.HelpRequest;
import com.example.vicoba.Service.HelpRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/help-requests")
public class HelpRequestController {

    @Autowired
    private HelpRequestService helpRequestService;

    // CREATE REQUEST (MEMBER)
    @PostMapping
    public HelpRequest create(@RequestBody HelpRequest request) {
        return helpRequestService.createRequest(request);
    }

    // GET ALL
    @GetMapping
    public List<HelpRequest> getAll() {
        return helpRequestService.getAll();
    }

    // GET BY MEMBER
    @GetMapping("/member/{memberId}")
    public List<HelpRequest> getByMember(@PathVariable Long memberId) {
        return helpRequestService.getByMember(memberId);
    }

    // APPROVE REQUEST
    @PutMapping("/{id}/approve")
    public HelpRequest approve(
            @PathVariable Long id,
            @RequestParam Double amount
    ) {
        return helpRequestService.approveRequest(id, amount);
    }

    // REJECT REQUEST
    @PutMapping("/{id}/reject")
    public HelpRequest reject(@PathVariable Long id) {
        return helpRequestService.rejectRequest(id);
    }
}