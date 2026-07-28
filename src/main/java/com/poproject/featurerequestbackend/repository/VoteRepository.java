package com.poproject.featurerequestbackend.repository;

import com.poproject.featurerequestbackend.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VoteRepository extends JpaRepository<Vote, UUID> {
    Optional<Vote> findByFeatureRequestIdAndVoterId(UUID featureRequestId, String voterId);
    long countByFeatureRequestId(UUID featureRequestId);
    void deleteByFeatureRequestIdAndVoterId(UUID featureRequestId, String voterId);

    List<Vote> findByFeatureRequestId(UUID featureRequestId);
}
