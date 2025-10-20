package com.example.carmanagement.controller;

import com.example.carmanagement.dto.CustomerCreateRequest;
import com.example.carmanagement.dto.CustomerDto;
import com.example.carmanagement.dto.CustomerUpdateRequest;
import com.example.carmanagement.service.CustomerService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<CustomerDto> list() {
        return customerService.list();
    }

    @PostMapping
    public ResponseEntity<CustomerDto> create(@Valid @RequestBody CustomerCreateRequest request) {
        CustomerDto created = customerService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/customers/" + created.getId())).body(created);
    }

    @PatchMapping("/{id}")
    public CustomerDto update(@PathVariable Long id, @Valid @RequestBody CustomerUpdateRequest request) {
        return customerService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
