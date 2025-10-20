package com.example.carmanagement.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CarCreateRequest {
    @NotBlank
    @Size(min = 11, max = 17)
    private String vin;

    @NotNull
    private Long manufacturerId;

    @NotBlank
    @Size(max = 100)
    private String model;

    @Min(1886)
    @Max(2100)
    private int year;

    @Size(max = 50)
    private String color;

    @Min(0)
    private int mileage = 0;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 13, fraction = 2)
    private BigDecimal price;

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }
    public Long getManufacturerId() { return manufacturerId; }
    public void setManufacturerId(Long manufacturerId) { this.manufacturerId = manufacturerId; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public int getMileage() { return mileage; }
    public void setMileage(int mileage) { this.mileage = mileage; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
