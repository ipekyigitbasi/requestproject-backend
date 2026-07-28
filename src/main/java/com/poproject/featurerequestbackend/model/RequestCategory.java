package com.poproject.featurerequestbackend.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RequestCategory {
    YENI_OZELLIK("Yeni Özellik"),
    IYILESTIRME("İyileştirme"),
    HATA_BILDIRIMI("Hata Bildirimi");

    private final String displayName;

    RequestCategory(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }

    @JsonCreator
    public static RequestCategory fromDisplayName(String displayName) {
        for (RequestCategory category : values()) {
            if (category.displayName.equals(displayName)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Bilinmeyen kategori: " + displayName);
    }
}