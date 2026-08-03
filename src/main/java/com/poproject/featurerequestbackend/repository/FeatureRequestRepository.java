package com.poproject.featurerequestbackend.repository;

import com.poproject.featurerequestbackend.model.FeatureRequest;
import com.poproject.featurerequestbackend.model.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FeatureRequestRepository extends JpaRepository<FeatureRequest, UUID>, JpaSpecificationExecutor<FeatureRequest> {
    long countByStatus(RequestStatus status);
}