package com.example.carmanagement.controller;

import com.example.carmanagement.dto.*;
import com.example.carmanagement.service.CarService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.net.URI;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cars")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public Page<CarDto> search(
        @RequestParam Optional<String> vin,
        @RequestParam Optional<String> model,
        @RequestParam Optional<String> manufacturer,
        @RequestParam Optional<Integer> yearMin,
        @RequestParam Optional<Integer> yearMax,
        @RequestParam Optional<BigDecimal> priceMin,
        @RequestParam Optional<BigDecimal> priceMax,
        @RequestParam Optional<String> status,
        Pageable pageable
    ) {
        return carService.search(vin, model, manufacturer, yearMin, yearMax, priceMin, priceMax, status, pageable);
    }

    @PostMapping
    public ResponseEntity<CarDto> create(@Valid @RequestBody CarCreateRequest request) {
        CarDto created = carService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/cars/" + created.getId())).body(created);
    }

    @PatchMapping("/{id}")
    public CarDto update(@PathVariable Long id, @Valid @RequestBody CarUpdateRequest request) {
        return carService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
