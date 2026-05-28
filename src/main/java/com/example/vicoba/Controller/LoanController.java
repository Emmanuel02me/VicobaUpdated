package com.example.vicoba.Controller;

import com.example.vicoba.Entity.Loan;
import com.example.vicoba.Entity.User;
import com.example.vicoba.Service.LoanService;
import com.example.vicoba.dto.CreateLoanRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// LoanController.java
@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    // Create loan – called by admin (creator = ADMIN)
    @PostMapping("/admin")
    public ResponseEntity<?> createLoanByAdmin(@RequestBody CreateLoanRequest request) {
        Loan loan = new Loan();
        loan.setMember(new User()); // just set id
        loan.getMember().setId(request.getMemberId());
        loan.setAmount(request.getAmount());
        loan.setInterestRate(request.getInterestRate());
        return ResponseEntity.ok(loanService.createLoan(loan, "ADMIN"));
    }

    // Create loan request by member (creator = MEMBER)
    @PostMapping("/member")
    public ResponseEntity<?> requestLoanByMember(@RequestBody CreateLoanRequest request,
            @RequestAttribute("userId") Long userId) {
        Loan loan = new Loan();
        loan.setMember(new User());
        loan.getMember().setId(userId); // the logged-in member's id
        loan.setAmount(request.getAmount());
        loan.setInterestRate(request.getInterestRate());
        return ResponseEntity.ok(loanService.createLoan(loan, "MEMBER"));
    }

    // Get all loans (admin view)
    @GetMapping
    public List<Loan> getAllLoans() {
        return loanService.getAllLoans();
    }

    // Get loans for the current logged-in member
    @GetMapping("/my")
    public ResponseEntity<List<Loan>> getMyLoans(@RequestAttribute("userId") Long userId) {
        return ResponseEntity.ok(loanService.getLoansByMember(userId));
    }

    // Approve loan – based on role
    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveLoan(@PathVariable Long id, @RequestAttribute("userId") Long userId,
            @RequestAttribute("role") String role) {
        // Determine role string – your JWT filter sets "ADMIN" or "MEMBER"
        try {
            Loan approved = loanService.approveLoan(id, role);
            return ResponseEntity.ok(approved);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Update status (admin only) – paid/defaulted
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            Loan updated = loanService.updateLoanStatus(id, status.toUpperCase());
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}