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
}
