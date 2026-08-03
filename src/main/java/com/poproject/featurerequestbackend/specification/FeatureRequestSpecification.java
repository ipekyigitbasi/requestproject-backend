package com.poproject.featurerequestbackend.specification;

import com.poproject.featurerequestbackend.model.FeatureRequest;
import com.poproject.featurerequestbackend.model.RequestCategory;
import com.poproject.featurerequestbackend.model.RequestStatus;
import com.poproject.featurerequestbackend.model.Vote;
import jakarta.persistence.criteria.Subquery;
import org.springframework.data.jpa.domain.Specification;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class FeatureRequestSpecification {

    public static Specification<FeatureRequest> hasSearchText(String search) {
        if (search == null || search.isBlank()) {
            return null;
        }
        String pattern = "%" + search.toLowerCase() + "%";
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("title")), pattern),
                cb.like(cb.lower(root.get("description")), pattern)
        );
    }

    public static Specification<FeatureRequest> hasStatus(RequestStatus status) {
        if (status == null) {
            return null;
        }
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<FeatureRequest> hasCategory(RequestCategory category) {
        if (category == null) {
            return null;
        }
        return (root, query, cb) -> cb.equal(root.get("category"), category);
    }

    public static Specification<FeatureRequest> createdAfter(LocalDate startDate) {
        if (startDate == null) {
            return null;
        }
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("createdAt"), startDate.atStartOfDay());
    }

    public static Specification<FeatureRequest> createdBefore(LocalDate endDate) {
        if (endDate == null) {
            return null;
        }
        return (root, query, cb) -> cb.lessThanOrEqualTo(root.get("createdAt"), endDate.atTime(23, 59, 59));
    }

    public static Specification<FeatureRequest> hasMinVotes(Integer minVotes) {
        if (minVotes == null) {
            return null;
        }
        return (root, query, cb) -> {
            Subquery<Long> subquery = query.subquery(Long.class);
            var voteRoot = subquery.from(Vote.class);
            subquery.select(cb.count(voteRoot.get("id")));
            subquery.where(cb.equal(voteRoot.get("featureRequestId"), root.get("id")));
            return cb.greaterThanOrEqualTo(subquery, minVotes.longValue());
        };
    }

    public static Specification<FeatureRequest> combine(
            String search, RequestStatus status, RequestCategory category,
            LocalDate startDate, LocalDate endDate, Integer minVotes
    ) {
        List<Specification<FeatureRequest>> specs = new ArrayList<>();

        Specification<FeatureRequest> searchSpec = hasSearchText(search);
        if (searchSpec != null) specs.add(searchSpec);

        Specification<FeatureRequest> statusSpec = hasStatus(status);
        if (statusSpec != null) specs.add(statusSpec);

        Specification<FeatureRequest> categorySpec = hasCategory(category);
        if (categorySpec != null) specs.add(categorySpec);

        Specification<FeatureRequest> afterSpec = createdAfter(startDate);
        if (afterSpec != null) specs.add(afterSpec);

        Specification<FeatureRequest> beforeSpec = createdBefore(endDate);
        if (beforeSpec != null) specs.add(beforeSpec);

        Specification<FeatureRequest> minVotesSpec = hasMinVotes(minVotes);
        if (minVotesSpec != null) specs.add(minVotesSpec);

        if (specs.isEmpty()) {
            return null;
        }

        return Specification.allOf(specs);
    }
}
