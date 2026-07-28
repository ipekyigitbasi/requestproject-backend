package com.poproject.featurerequestbackend.dto;

import com.poproject.featurerequestbackend.model.RequestStatus;

public record StatusCountResponse(RequestStatus status, long count) {}