package com.example.vicoba.Repository;

import com.example.vicoba.Entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByMember_Id(Long memberId); // changed
}