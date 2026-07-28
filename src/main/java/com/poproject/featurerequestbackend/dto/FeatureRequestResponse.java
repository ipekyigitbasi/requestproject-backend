package com.poproject.featurerequestbackend.dto;

import com.poproject.featurerequestbackend.model.RequestCategory;
import com.poproject.featurerequestbackend.model.RequestStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class FeatureRequestResponse {
    private UUID id;
    private String title;
    private String description;
    private RequestCategory category;
    private String expectedBenefit;
    private RequestStatus status;
    private int voteCount;
    private boolean votedByCurrentUser;
    private LocalDateTime createdAt;
    private String decisionNote;
    private String attachmentName;
    private String attachmentDataUrl;
}
