package com.example.vicoba.Service;

import com.example.vicoba.Entity.Loan;
import com.example.vicoba.Entity.User;
import com.example.vicoba.Repository.UserRepository;
import com.example.vicoba.Repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

// LoanService.java
@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private UserRepository userRepository;

    public Loan createLoan(Loan loan, String creatorRole) {
        User member = userRepository.findById(loan.getMember().getId())
                .orElseThrow(() -> new RuntimeException("Member not found"));
        loan.setMember(member);
        loan.setIssuedDate(LocalDate.now());
        double interest = (loan.getAmount() * loan.getInterestRate()) / 100;
        loan.setTotalAmount(loan.getAmount() + interest);
        loan.setStatus("PENDING");
        loan.setCreatedBy(creatorRole); // set who created it
        return loanRepository.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public List<Loan> getLoansByMember(Long memberId) {
        return loanRepository.findByMember_Id(memberId);
    }

    public Loan getLoanById(Long id) {
        return loanRepository.findById(id).orElse(null);
    }

    // Approve a loan – the approver must be the opposite role
    public Loan approveLoan(Long loanId, String approverRole) {
        Loan loan = getLoanById(loanId);
        if (loan == null)
            throw new RuntimeException("Loan not found");
        if (!"PENDING".equals(loan.getStatus())) {
            throw new RuntimeException("Only pending loans can be approved");
        }
        // Check consent: if created by ADMIN, only MEMBER can approve; if created by
        // MEMBER, only ADMIN can approve
        if (loan.getCreatedBy().equals(approverRole)) {
            throw new RuntimeException("You cannot approve your own request");
        }
        loan.setStatus("APPROVED");
        return loanRepository.save(loan);
    }

    // Admin marks loan as PAID or DEFAULTED
    public Loan updateLoanStatus(Long loanId, String newStatus) {
        Loan loan = getLoanById(loanId);
        if (loan == null)
            throw new RuntimeException("Loan not found");
        if (!"APPROVED".equals(loan.getStatus())) {
            throw new RuntimeException("Only approved loans can change to PAID/DEFAULTED");
        }
        if (!List.of("PAID", "DEFAULTED").contains(newStatus)) {
            throw new RuntimeException("Invalid status");
        }
        loan.setStatus(newStatus);
        return loanRepository.save(loan);
    }
}