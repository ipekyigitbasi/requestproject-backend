package com.poproject.featurerequestbackend.mapper;

import com.poproject.featurerequestbackend.dto.CreateFeatureRequestDto;
import com.poproject.featurerequestbackend.dto.FeatureRequestResponse;
import com.poproject.featurerequestbackend.model.FeatureRequest;
import org.springframework.stereotype.Component;

@Component
public class FeatureRequestMapper {

    public FeatureRequestResponse toResponse(FeatureRequest entity, long voteCount, boolean votedByCurrentUser) {
        return new FeatureRequestResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getCategory(),
                entity.getExpectedBenefit(),
                entity.getStatus(),
                (int) voteCount,
                votedByCurrentUser,
                entity.getCreatedAt(),
                entity.getDecisionNote(),
                entity.getAttachmentName(),
                entity.getAttachmentDataUrl()
        );
    }

    public FeatureRequest toEntity(CreateFeatureRequestDto dto) {
        FeatureRequest entity = new FeatureRequest();
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setCategory(dto.getCategory());
        entity.setExpectedBenefit(dto.getExpectedBenefit());
        entity.setAttachmentName(dto.getAttachmentName());
        entity.setAttachmentDataUrl(dto.getAttachmentDataUrl());
        return entity;
    }
}