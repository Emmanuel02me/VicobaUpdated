package com.example.vicoba.Controller;

import com.example.vicoba.Entity.Contribution;
import com.example.vicoba.Service.ContributionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contributions")
public class ContributionController {

    @Autowired
    private ContributionService contributionService;

    // ADD CONTRIBUTION
    @PostMapping
    public Contribution createContribution(@RequestBody Contribution contribution) {
        return contributionService.saveContribution(contribution);
    }

    // GET ALL
    @GetMapping
    public List<Contribution> getAll() {
        return contributionService.getAllContributions();
    }

    // GET BY MEMBER
    @GetMapping("/member/{memberId}")
    public List<Contribution> getByMember(@PathVariable Long memberId) {
        return contributionService.getByMember(memberId);
    }
}