package com.example.carmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ManufacturerUpdateRequest {
    @NotBlank
    @Size(max = 100)
    private String country;

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
