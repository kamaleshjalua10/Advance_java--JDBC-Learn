package com.example.carmanagement.mapper;

import com.example.carmanagement.dto.SaleCreateRequest;
import com.example.carmanagement.dto.SaleDto;
import com.example.carmanagement.model.Car;
import com.example.carmanagement.model.Customer;
import com.example.carmanagement.model.Sale;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface SaleMapper {
    @Mapping(target = "carId", source = "car.id")
    @Mapping(target = "customerId", source = "customer.id")
    SaleDto toDto(Sale entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "car", expression = "java(car)")
    @Mapping(target = "customer", expression = "java(customer)")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Sale fromCreate(SaleCreateRequest request, Car car, Customer customer);
}
