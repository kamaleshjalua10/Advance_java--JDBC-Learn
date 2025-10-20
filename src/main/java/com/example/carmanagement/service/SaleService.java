package com.example.carmanagement.service;

import com.example.carmanagement.dto.SaleCreateRequest;
import com.example.carmanagement.dto.SaleDto;
import com.example.carmanagement.dto.SaleUpdateRequest;
import com.example.carmanagement.exception.BadRequestException;
import com.example.carmanagement.mapper.SaleMapper;
import com.example.carmanagement.model.Car;
import com.example.carmanagement.model.Sale;
import com.example.carmanagement.repository.SaleRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SaleService {
    private final SaleRepository saleRepository;
    private final SaleMapper saleMapper;
    private final CarService carService;
    private final CustomerService customerService;

    public SaleService(SaleRepository saleRepository, SaleMapper saleMapper, CarService carService, CustomerService customerService) {
        this.saleRepository = saleRepository;
        this.saleMapper = saleMapper;
        this.carService = carService;
        this.customerService = customerService;
    }

    @Transactional(readOnly = true)
    public Page<SaleDto> list(Pageable pageable) {
        return saleRepository.findAll(pageable).map(saleMapper::toDto);
    }

    @Transactional
    public SaleDto create(SaleCreateRequest request) {
        Car car = carService.getEntity(request.getCarId());
        if (car.getStatus() == Car.Status.SOLD) {
            throw new BadRequestException("Car already sold");
        }
        Sale entity = saleMapper.fromCreate(request, car, customerService.getEntity(request.getCustomerId()));
        car.setStatus(Car.Status.SOLD);
        Sale saved = saleRepository.save(entity);
        return saleMapper.toDto(saved);
    }

    @Transactional
    public SaleDto update(Long id, SaleUpdateRequest request) {
        Sale sale = saleRepository.findById(id).orElseThrow();
        if (request.getSaleDate() != null) sale.setSaleDate(request.getSaleDate());
        if (request.getSalePrice() != null) sale.setSalePrice(request.getSalePrice());
        if (request.getNotes() != null) sale.setNotes(request.getNotes());
        return saleMapper.toDto(saleRepository.save(sale));
    }

    @Transactional
    public void delete(Long id) {
        Sale sale = saleRepository.findById(id).orElseThrow();
        saleRepository.delete(sale);
    }
}
