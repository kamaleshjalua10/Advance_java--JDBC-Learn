package com.example.carmanagement.controller;

import com.example.carmanagement.dto.ManufacturerCreateRequest;
import com.example.carmanagement.dto.ManufacturerDto;
import com.example.carmanagement.service.ManufacturerService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/manufacturers")
public class ManufacturerController {
    private final ManufacturerService manufacturerService;

    public ManufacturerController(ManufacturerService manufacturerService) {
        this.manufacturerService = manufacturerService;
    }

    @GetMapping
    public List<ManufacturerDto> list() {
        return manufacturerService.listAll();
    }

    @PostMapping
    public ResponseEntity<ManufacturerDto> create(@Valid @RequestBody ManufacturerCreateRequest request) {
        ManufacturerDto created = manufacturerService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/manufacturers/" + created.getId())).body(created);
    }
}
