package com.poproject.featurerequestbackend.controller;

import com.poproject.featurerequestbackend.dto.VoteDetailResponse;
import com.poproject.featurerequestbackend.service.VoteService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/votes")
@CrossOrigin(origins = "http://localhost:5173")
public class VoteController {

    private final VoteService voteService;

    public VoteController(VoteService voteService) {
        this.voteService = voteService;
    }

    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @GetMapping
    public Page<VoteDetailResponse> getAllVotes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return voteService.getAllVotes(pageable);
    }

    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @GetMapping("/request/{featureRequestId}")
    public List<VoteDetailResponse> getVotesForRequest(@PathVariable UUID featureRequestId) {
        return voteService.getVotesForRequest(featureRequestId);
    }
}