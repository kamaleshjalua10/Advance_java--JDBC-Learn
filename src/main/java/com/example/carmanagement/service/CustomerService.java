package com.example.carmanagement.service;

import com.example.carmanagement.dto.CustomerCreateRequest;
import com.example.carmanagement.dto.CustomerDto;
import com.example.carmanagement.dto.CustomerUpdateRequest;
import com.example.carmanagement.exception.ConflictException;
import com.example.carmanagement.exception.NotFoundException;
import com.example.carmanagement.mapper.CustomerMapper;
import com.example.carmanagement.model.Customer;
import com.example.carmanagement.repository.CustomerRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Transactional(readOnly = true)
    public List<CustomerDto> list() {
        return customerRepository.findAll().stream().map(customerMapper::toDto).toList();
    }

    @Transactional
    public CustomerDto create(CustomerCreateRequest request) {
        if (customerRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new ConflictException("Email already exists");
        }
        Customer entity = customerMapper.fromCreate(request);
        return customerMapper.toDto(customerRepository.save(entity));
    }

    @Transactional
    public CustomerDto update(Long id, CustomerUpdateRequest request) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
        if (request.getEmail() != null) customer.setEmail(request.getEmail());
        if (request.getPhone() != null) customer.setPhone(request.getPhone());
        return customerMapper.toDto(customerRepository.save(customer));
    }

    @Transactional
    public void delete(Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
        customerRepository.delete(customer);
    }

    @Transactional(readOnly = true)
    public Customer getEntity(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
    }
}
