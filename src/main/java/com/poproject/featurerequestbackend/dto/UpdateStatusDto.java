package com.poproject.featurerequestbackend.dto;

import com.poproject.featurerequestbackend.model.RequestStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateStatusDto(
        @NotNull(message = "Durum belirtilmelidir") RequestStatus status,
        @Size(max = 1000, message = "Karar notu en fazla 1000 karakter olabilir") String decisionNote
) {}
