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

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class FeatureRequestService {

    private final FeatureRequestRepository repository;
    private final VoteRepository voteRepository;
    private final FeatureRequestMapper mapper;

    public FeatureRequestService(FeatureRequestRepository repository, VoteRepository voteRepository, FeatureRequestMapper mapper) {
        this.repository = repository;
        this.voteRepository = voteRepository;
        this.mapper = mapper;
    }

    public Page<FeatureRequestResponse> getAllRequests(Pageable pageable, String voterId) {
        return repository.findAll(pageable)
                .map(entity -> toResponseWithVotes(entity, voterId));
    }

    public FeatureRequestResponse createRequest(CreateFeatureRequestDto dto, String voterId) {
        FeatureRequest entity = mapper.toEntity(dto);
        entity.setStatus(RequestStatus.DEGERLENDIRILIYOR);
        entity.setCreatedAt(LocalDateTime.now());

        FeatureRequest saved = repository.save(entity);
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
        entity.setStatus(dto.status());
        entity.setDecisionNote(dto.decisionNote());

        FeatureRequest saved = repository.save(entity);
        return toResponseWithVotes(saved, voterId);
    }

    public void deleteRequest(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Talep bulunamadı: " + id);
        }
        repository.deleteById(id);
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

    private FeatureRequest findEntityOrThrow(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Talep bulunamadı: " + id));
    }
}