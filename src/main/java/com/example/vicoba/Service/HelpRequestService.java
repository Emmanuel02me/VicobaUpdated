package com.example.vicoba.Service;

import com.example.vicoba.Entity.HelpRequest;
import com.example.vicoba.Repository.HelpRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class HelpRequestService {

    @Autowired
    private HelpRequestRepository helpRequestRepository;

    // CREATE REQUEST (MEMBER)
    public HelpRequest createRequest(HelpRequest request) {
        request.setRequestDate(LocalDateTime.now());
        request.setStatus("PENDING");
        return helpRequestRepository.save(request);
    }

    public List<HelpRequest> getAll() {
        return helpRequestRepository.findAll();
    }

    public List<HelpRequest> getByMember(Long memberId) {
        return helpRequestRepository.findByMemberId(memberId);
    }

    // APPROVE REQUEST
    public HelpRequest approveRequest(Long id, Double approvedAmount) {
        HelpRequest req = helpRequestRepository.findById(id).orElse(null);

        if (req != null) {
            req.setStatus("APPROVED");
            req.setApprovedAmount(approvedAmount);
            req.setDecisionDate(LocalDateTime.now());
            return helpRequestRepository.save(req);
        }

        return null;
    }

    // REJECT REQUEST
    public HelpRequest rejectRequest(Long id) {
        HelpRequest req = helpRequestRepository.findById(id).orElse(null);

        if (req != null) {
            req.setStatus("REJECTED");
            req.setDecisionDate(LocalDateTime.now());
            return helpRequestRepository.save(req);
        }

        return null;
    }
}