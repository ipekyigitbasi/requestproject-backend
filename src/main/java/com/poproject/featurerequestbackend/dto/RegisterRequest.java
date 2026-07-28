package com.poproject.featurerequestbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "E-posta boş olamaz") @Email(message = "Geçerli bir e-posta girin") String email,
        @NotBlank(message = "Şifre boş olamaz") @Size(min = 6, message = "Şifre en az 6 karakter olmalı") String password,
        @NotBlank(message = "Ad soyad boş olamaz") String fullName
) {}