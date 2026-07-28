package com.poproject.featurerequestbackend.dto;

import com.poproject.featurerequestbackend.model.Role;

public record AuthResponse(String token, String email, String fullName, Role role) {}