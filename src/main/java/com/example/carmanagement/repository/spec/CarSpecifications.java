package com.example.carmanagement.repository.spec;

import com.example.carmanagement.model.Car;
import jakarta.persistence.criteria.JoinType;
import java.math.BigDecimal;
import org.springframework.data.jpa.domain.Specification;

public final class CarSpecifications {
    private CarSpecifications() {}

    public static Specification<Car> hasVinLike(String vin) {
        return (root, query, cb) -> vin == null || vin.isBlank()
            ? cb.conjunction()
            : cb.like(cb.lower(root.get("vin")), "%" + vin.toLowerCase() + "%");
    }

    public static Specification<Car> hasModelLike(String model) {
        return (root, query, cb) -> model == null || model.isBlank()
            ? cb.conjunction()
            : cb.like(cb.lower(root.get("model")), "%" + model.toLowerCase() + "%");
    }

    public static Specification<Car> byManufacturerName(String manufacturerName) {
        return (root, query, cb) -> manufacturerName == null || manufacturerName.isBlank()
            ? cb.conjunction()
            : cb.like(cb.lower(root.join("manufacturer", JoinType.LEFT).get("name")), "%" + manufacturerName.toLowerCase() + "%");
    }

    public static Specification<Car> priceBetween(BigDecimal min, BigDecimal max) {
        return (root, query, cb) -> {
            if (min == null && max == null) return cb.conjunction();
            if (min != null && max != null) return cb.between(root.get("price"), min, max);
            if (min != null) return cb.greaterThanOrEqualTo(root.get("price"), min);
            return cb.lessThanOrEqualTo(root.get("price"), max);
        };
    }

    public static Specification<Car> yearBetween(Integer min, Integer max) {
        return (root, query, cb) -> {
            if (min == null && max == null) return cb.conjunction();
            if (min != null && max != null) return cb.between(root.get("year"), min, max);
            if (min != null) return cb.greaterThanOrEqualTo(root.get("year"), min);
            return cb.lessThanOrEqualTo(root.get("year"), max);
        };
    }

    public static Specification<Car> withStatus(Car.Status status) {
        return (root, query, cb) -> status == null ? cb.conjunction() : cb.equal(root.get("status"), status);
    }
}
