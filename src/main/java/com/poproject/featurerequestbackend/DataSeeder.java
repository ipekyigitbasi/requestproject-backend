package com.poproject.featurerequestbackend;

import com.poproject.featurerequestbackend.model.FeatureRequest;
import com.poproject.featurerequestbackend.model.RequestCategory;
import com.poproject.featurerequestbackend.model.RequestStatus;
import com.poproject.featurerequestbackend.repository.FeatureRequestRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// @Component
public class DataSeeder implements CommandLineRunner {

    private final FeatureRequestRepository repository;

    public DataSeeder(FeatureRequestRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }

        repository.save(new FeatureRequest(
                null,
                "Karanlık mod desteği",
                "Uygulamayı gece kullanırken göz yormasın diye karanlık tema istiyorum.",
                RequestCategory.YENI_OZELLIK,
                "Uzun süreli kullanımda göz yorgunluğunu azaltır.",
                RequestStatus.DEGERLENDIRILIYOR,
                LocalDateTime.of(2026, 7, 1, 0, 0),
                null,
                null,
                null,
                null,
                null,
                null,
                false,  // ← yeni: deleted
                null,   // ← yeni: deletedAt
                null
        ));

        repository.save(new FeatureRequest(
                null,
                "Excel export özelliği",
                "Talep listesini Excel olarak indirebilmek istiyorum.",
                RequestCategory.YENI_OZELLIK,
                "Raporlama sürecini hızlandırır.",
                RequestStatus.PLANLANDI,
                LocalDateTime.of(2026, 6, 15, 0, 0),
                "Q3 planına eklendi, sprint 4te başlanacak.",
                null,
                null,
                null,
                null,
                null,
                false,  // ← yeni: deleted
                null,   // ← yeni: deletedAt
                null
        ));

        repository.save(new FeatureRequest(
                null,
                "Bildirim sesini kapatma",
                "Yeni talep geldiğinde çalan sesi kapatabilmek istiyorum.",
                RequestCategory.IYILESTIRME,
                "Açık ofislerde rahatsızlık vermez.",
                RequestStatus.REDDEDILDI,
                LocalDateTime.of(2026, 5, 20, 0, 0),
                "Bildirim ayarları genel ayarlarda zaten mevcut, ayrı özellik gerekmiyor.",
                null,
                null,
                null,
                null,
                null,
                false,  // ← yeni: deleted
                null,   // ← yeni: deletedAt
                null
        ));

        System.out.println("Başlangıç verisi eklendi.");
    }
}