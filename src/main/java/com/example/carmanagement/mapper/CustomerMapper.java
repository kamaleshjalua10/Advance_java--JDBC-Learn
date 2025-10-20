package com.example.carmanagement.mapper;

import com.example.carmanagement.dto.CustomerCreateRequest;
import com.example.carmanagement.dto.CustomerDto;
import com.example.carmanagement.model.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(Customer entity);
    Customer fromCreate(CustomerCreateRequest request);
}
