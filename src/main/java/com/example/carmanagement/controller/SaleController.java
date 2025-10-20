package com.example.carmanagement.controller;

import com.example.carmanagement.dto.SaleCreateRequest;
import com.example.carmanagement.dto.SaleDto;
import com.example.carmanagement.dto.SaleUpdateRequest;
import com.example.carmanagement.service.SaleService;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/sales")
public class SaleController {
    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @GetMapping
    public Page<SaleDto> list(Pageable pageable) {
        return saleService.list(pageable);
    }

    @PostMapping
    public ResponseEntity<SaleDto> create(@Valid @RequestBody SaleCreateRequest request) {
        SaleDto created = saleService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/sales/" + created.getId())).body(created);
    }

    @PatchMapping("/{id}")
    public SaleDto update(@PathVariable Long id, @Valid @RequestBody SaleUpdateRequest request) {
        return saleService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        saleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
