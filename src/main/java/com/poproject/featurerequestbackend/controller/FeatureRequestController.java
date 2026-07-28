package com.poproject.featurerequestbackend.controller;

import com.poproject.featurerequestbackend.dto.CreateFeatureRequestDto;
import com.poproject.featurerequestbackend.dto.FeatureRequestResponse;
import com.poproject.featurerequestbackend.dto.UpdateStatusDto;
import com.poproject.featurerequestbackend.service.FeatureRequestService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.poproject.featurerequestbackend.dto.StatusCountResponse;
import java.util.List;

import java.util.UUID;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "http://localhost:5173")
public class FeatureRequestController {

    private final FeatureRequestService service;

    public FeatureRequestController(FeatureRequestService service) {
        this.service = service;
    }

    @GetMapping
    public Page<FeatureRequestResponse> getAllRequests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestHeader("X-Voter-Id") String voterId) {
        Pageable pageable = PageRequest.of(page, size);
        return service.getAllRequests(pageable, voterId);
    }

    @PostMapping
    public FeatureRequestResponse createRequest(@Valid @RequestBody CreateFeatureRequestDto dto, @RequestHeader("X-Voter-Id") String voterId) {
        return service.createRequest(dto, voterId);
    }

    @PutMapping("/{id}/vote")
    public FeatureRequestResponse toggleVote(@PathVariable UUID id, @RequestHeader("X-Voter-Id") String voterId) {
        return service.toggleVote(id, voterId);
    }

    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @PutMapping("/{id}/status")
    public FeatureRequestResponse updateStatus(@PathVariable UUID id, @Valid @RequestBody UpdateStatusDto dto, @RequestHeader("X-Voter-Id") String voterId) {
        return service.updateStatus(id, dto, voterId);
    }

    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @DeleteMapping("/{id}")
    public void deleteRequest(@PathVariable UUID id) {
        service.deleteRequest(id);
    }

    @GetMapping("/stats")
    public List<StatusCountResponse> getStatusCounts() {
        return service.getStatusCounts();
    }
}