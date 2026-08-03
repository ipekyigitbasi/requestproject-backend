package com.poproject.featurerequestbackend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "feature_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(org.springframework.data.jpa.domain.support.AuditingEntityListener.class)
@org.hibernate.annotations.SQLRestriction("deleted = false")
public class FeatureRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestCategory category;

    @Column(nullable = false, length = 1000)
    private String expectedBenefit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(length = 1000)
    private String decisionNote;

    private String attachmentName;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String attachmentDataUrl;

    @org.springframework.data.annotation.CreatedBy
    @Column(name = "created_by_audit", updatable = false)
    private String createdByAudit;

    @org.springframework.data.annotation.LastModifiedDate
    @Column(name = "last_modified_at")
    private LocalDateTime lastModifiedAt;

    @org.springframework.data.annotation.LastModifiedBy
    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(nullable = false)
    private Boolean deleted = false;

    private LocalDateTime deletedAt;

    private String deletedBy;
}
