package com.poproject.featurerequestbackend.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RequestStatus {
    DEGERLENDIRILIYOR("Değerlendiriliyor"),
    PLANLANDI("Planlandı"),
    GELISTIRILIYOR("Geliştiriliyor"),
    TAMAMLANDI("Tamamlandı"),
    REDDEDILDI("Reddedildi");

    private final String displayName;

    RequestStatus(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }

    @JsonCreator
    public static RequestStatus fromDisplayName(String displayName) {
        for (RequestStatus status : values()) {
            if (status.displayName.equals(displayName)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Bilinmeyen durum: " + displayName);
    }
}