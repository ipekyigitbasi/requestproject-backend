package com.poproject.featurerequestbackend.service;

import com.poproject.featurerequestbackend.dto.VoteDetailResponse;
import com.poproject.featurerequestbackend.model.FeatureRequest;
import com.poproject.featurerequestbackend.model.Vote;
import com.poproject.featurerequestbackend.repository.FeatureRequestRepository;
import com.poproject.featurerequestbackend.repository.VoteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VoteService {

    private final VoteRepository voteRepository;
    private final FeatureRequestRepository featureRequestRepository;

    public VoteService(VoteRepository voteRepository, FeatureRequestRepository featureRequestRepository) {
        this.voteRepository = voteRepository;
        this.featureRequestRepository = featureRequestRepository;
    }

    public Page<VoteDetailResponse> getAllVotes(Pageable pageable) {
        Page<Vote> votesPage = voteRepository.findAll(pageable);

        List<UUID> requestIds = votesPage.getContent().stream()
                .map(Vote::getFeatureRequestId)
                .distinct()
                .toList();

        Map<UUID, String> titlesById = featureRequestRepository.findAllById(requestIds).stream()
                .collect(Collectors.toMap(FeatureRequest::getId, FeatureRequest::getTitle));

        return votesPage.map(vote -> new VoteDetailResponse(
                vote.getId(),
                vote.getFeatureRequestId(),
                titlesById.getOrDefault(vote.getFeatureRequestId(), "(silinmiş talep)"),
                vote.getVoterId(),
                vote.getCreatedAt()
        ));
    }
    public List<VoteDetailResponse> getVotesForRequest(UUID featureRequestId) {
        List<Vote> votes = voteRepository.findByFeatureRequestId(featureRequestId);
        return votes.stream()
                .map(vote -> new VoteDetailResponse(
                        vote.getId(),
                        vote.getFeatureRequestId(),
                        null,
                        vote.getVoterId(),
                        vote.getCreatedAt()
                ))
                .toList();
    }
}