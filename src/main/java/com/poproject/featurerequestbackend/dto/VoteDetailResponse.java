package com.poproject.featurerequestbackend.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record VoteDetailResponse(
        UUID id,
        UUID featureRequestId,
        String featureRequestTitle,
        String voterId,
        LocalDateTime createdAt
) {}