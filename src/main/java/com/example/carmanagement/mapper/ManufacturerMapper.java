package com.example.carmanagement.mapper;

import com.example.carmanagement.dto.ManufacturerCreateRequest;
import com.example.carmanagement.dto.ManufacturerDto;
import com.example.carmanagement.model.Manufacturer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ManufacturerMapper {
    ManufacturerDto toDto(Manufacturer entity);
    Manufacturer fromCreate(ManufacturerCreateRequest request);
}
