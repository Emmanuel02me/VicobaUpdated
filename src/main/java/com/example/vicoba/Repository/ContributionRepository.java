package com.example.vicoba.Repository;

import com.example.vicoba.Entity.Contribution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContributionRepository extends JpaRepository<Contribution, Long> {

    List<Contribution> findByMemberId(Long memberId);
}