package com.poproject.featurerequestbackend.service;

import com.poproject.featurerequestbackend.dto.CreateFeatureRequestDto;
import com.poproject.featurerequestbackend.dto.FeatureRequestResponse;
import com.poproject.featurerequestbackend.dto.StatusCountResponse;
import com.poproject.featurerequestbackend.dto.UpdateStatusDto;
import com.poproject.featurerequestbackend.exception.ResourceNotFoundException;
import com.poproject.featurerequestbackend.mapper.FeatureRequestMapper;
import com.poproject.featurerequestbackend.model.FeatureRequest;
import com.poproject.featurerequestbackend.model.RequestStatus;
import com.poproject.featurerequestbackend.model.Vote;
import com.poproject.featurerequestbackend.repository.FeatureRequestRepository;
import com.poproject.featurerequestbackend.repository.VoteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.poproject.featurerequestbackend.model.RequestCategory;
import com.poproject.featurerequestbackend.specification.FeatureRequestSpecification;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;
import com.poproject.featurerequestbackend.model.StatusHistory;
import com.poproject.featurerequestbackend.repository.StatusHistoryRepository;

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class FeatureRequestService {

    private final FeatureRequestRepository repository;
    private final VoteRepository voteRepository;
    private final FeatureRequestMapper mapper;
    private final StatusHistoryRepository statusHistoryRepository;   // ← yeni eklenen

    public FeatureRequestService(
            FeatureRequestRepository repository,
            VoteRepository voteRepository,
            FeatureRequestMapper mapper,
            StatusHistoryRepository statusHistoryRepository          // ← yeni eklenen
    ) {
        this.repository = repository;
        this.voteRepository = voteRepository;
        this.mapper = mapper;
        this.statusHistoryRepository = statusHistoryRepository;      // ← yeni eklenen
    }

    public Page<FeatureRequestResponse> getAllRequests(
            Pageable pageable, String voterId, String search, RequestStatus status,
            RequestCategory category, LocalDate startDate, LocalDate endDate, Integer minVotes
    ) {
        Specification<FeatureRequest> spec = FeatureRequestSpecification.combine(
                search, status, category, startDate, endDate, minVotes
        );
        return repository.findAll(spec, pageable)
                .map(entity -> toResponseWithVotes(entity, voterId));
    }

    public FeatureRequestResponse createRequest(CreateFeatureRequestDto dto, String voterId) {
        FeatureRequest entity = mapper.toEntity(dto);
        entity.setStatus(RequestStatus.DEGERLENDIRILIYOR);
        entity.setCreatedAt(LocalDateTime.now());

        FeatureRequest saved = repository.save(entity);

        StatusHistory history = new StatusHistory(
                null, saved.getId(), null, saved.getStatus(),
                getCurrentUsername(), LocalDateTime.now(), "Talep oluşturuldu"
        );
        statusHistoryRepository.save(history);

        return toResponseWithVotes(saved, voterId);
    }

    public FeatureRequestResponse toggleVote(UUID id, String voterId) {
        FeatureRequest entity = findEntityOrThrow(id);

        voteRepository.findByFeatureRequestIdAndVoterId(id, voterId).ifPresentOrElse(
                existingVote -> voteRepository.delete(existingVote),
                () -> {
                    Vote vote = new Vote(null, id, voterId, LocalDateTime.now());
                    voteRepository.save(vote);
                }
        );

        return toResponseWithVotes(entity, voterId);
    }

    public FeatureRequestResponse updateStatus(UUID id, UpdateStatusDto dto, String voterId) {
        FeatureRequest entity = findEntityOrThrow(id);
        RequestStatus oldStatus = entity.getStatus();

        entity.setStatus(dto.status());
        entity.setDecisionNote(dto.decisionNote());

        FeatureRequest saved = repository.save(entity);

        StatusHistory history = new StatusHistory(
                null, saved.getId(), oldStatus, dto.status(),
                getCurrentUsername(), LocalDateTime.now(), dto.decisionNote()
        );
        statusHistoryRepository.save(history);

        return toResponseWithVotes(saved, voterId);
    }

    public void deleteRequest(UUID id) {
        FeatureRequest entity = findEntityOrThrow(id);
        entity.setDeleted(true);
        entity.setDeletedAt(LocalDateTime.now());
        entity.setDeletedBy(getCurrentUsername());
        repository.save(entity);
    }

    public List<StatusCountResponse> getStatusCounts() {
        List<StatusCountResponse> counts = new ArrayList<>();
        for (RequestStatus status : RequestStatus.values()) {
            counts.add(new StatusCountResponse(status, repository.countByStatus(status)));
        }
        return counts;
    }

    private FeatureRequestResponse toResponseWithVotes(FeatureRequest entity, String voterId) {
        long voteCount = voteRepository.countByFeatureRequestId(entity.getId());
        boolean votedByCurrentUser = voteRepository
                .findByFeatureRequestIdAndVoterId(entity.getId(), voterId)
                .isPresent();
        return mapper.toResponse(entity, voteCount, votedByCurrentUser);
    }

    public List<StatusHistory> getHistoryForRequest(UUID id) {
        return statusHistoryRepository.findByFeatureRequestIdOrderByChangedAtDesc(id);
    }

    private FeatureRequest findEntityOrThrow(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Talep bulunamadı: " + id));
    }
    private String getCurrentUsername() {
        var authentication = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            return "Anonim";
        }
        return authentication.getName();
    }
}