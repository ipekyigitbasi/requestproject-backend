package com.poproject.featurerequestbackend.dto;

import com.poproject.featurerequestbackend.model.RequestCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFeatureRequestDto {

    @NotBlank(message = "Başlık boş olamaz")
    @Size(max = 255, message = "Başlık en fazla 255 karakter olabilir")
    private String title;

    @NotBlank(message = "Açıklama boş olamaz")
    @Size(max = 2000, message = "Açıklama en fazla 2000 karakter olabilir")
    private String description;

    @NotNull(message = "Kategori seçilmelidir")
    private RequestCategory category;

    @NotBlank(message = "Beklenen fayda boş olamaz")
    @Size(max = 1000, message = "Beklenen fayda en fazla 1000 karakter olabilir")
    private String expectedBenefit;

    private String attachmentName;
    private String attachmentDataUrl;
}
