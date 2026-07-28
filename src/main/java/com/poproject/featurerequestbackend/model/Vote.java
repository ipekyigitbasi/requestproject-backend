package com.poproject.featurerequestbackend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "votes", uniqueConstraints = @UniqueConstraint(columnNames = {"feature_request_id", "voter_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "feature_request_id", nullable = false)
    private UUID featureRequestId;

    @Column(name = "voter_id", nullable = false)
    private String voterId;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}