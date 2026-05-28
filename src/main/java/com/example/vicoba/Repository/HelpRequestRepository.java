package com.example.vicoba.Repository;

import com.example.vicoba.Entity.HelpRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HelpRequestRepository extends JpaRepository<HelpRequest, Long> {

    List<HelpRequest> findByMemberId(Long memberId);

    List<HelpRequest> findByStatus(String status);
}