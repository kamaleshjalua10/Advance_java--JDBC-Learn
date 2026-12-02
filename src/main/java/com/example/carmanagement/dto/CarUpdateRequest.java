package com.example.carmanagement.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CarUpdateRequest {
    @Size(max = 50)
    private String color;

    @Min(0)
    private Integer mileage;

    private String status; // enum string

    @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 13, fraction = 2)
    private BigDecimal price;

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Integer getMileage() { return mileage; }
    public void setMileage(Integer mileage) { this.mileage = mileage; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
