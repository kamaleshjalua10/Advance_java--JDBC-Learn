package com.example.carmanagement.mapper;

import com.example.carmanagement.dto.CarCreateRequest;
import com.example.carmanagement.dto.CarDto;
import com.example.carmanagement.model.Car;
import com.example.carmanagement.model.Manufacturer;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CarMapper {
    @Mapping(target = "manufacturerName", source = "manufacturer.name")
    @Mapping(target = "status", expression = "java(entity.getStatus().name())")
    CarDto toDto(Car entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "manufacturer", expression = "java(manufacturer)" )
    @Mapping(target = "status", constant = "AVAILABLE")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Car fromCreate(CarCreateRequest request, Manufacturer manufacturer);
}
