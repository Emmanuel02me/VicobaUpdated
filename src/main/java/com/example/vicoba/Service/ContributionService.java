package com.example.vicoba.Service;

import com.example.vicoba.Entity.Contribution;
import com.example.vicoba.Repository.ContributionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ContributionService {

    @Autowired
    private ContributionRepository contributionRepository;

    public Contribution saveContribution(Contribution contribution) {
        contribution.setContributionDate(LocalDate.now());
        return contributionRepository.save(contribution);
    }

    public List<Contribution> getAllContributions() {
        return contributionRepository.findAll();
    }

    public List<Contribution> getByMember(Long memberId) {
        return contributionRepository.findByMemberId(memberId);
    }
}