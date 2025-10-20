package com.example.carmanagement.service;

import com.example.carmanagement.dto.*;
import com.example.carmanagement.exception.ConflictException;
import com.example.carmanagement.exception.NotFoundException;
import com.example.carmanagement.mapper.CarMapper;
import com.example.carmanagement.model.Car;
import com.example.carmanagement.model.Manufacturer;
import com.example.carmanagement.repository.CarRepository;
import com.example.carmanagement.repository.spec.CarSpecifications;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CarService {
    private final CarRepository carRepository;
    private final CarMapper carMapper;
    private final ManufacturerService manufacturerService;

    public CarService(CarRepository carRepository, CarMapper carMapper, ManufacturerService manufacturerService) {
        this.carRepository = carRepository;
        this.carMapper = carMapper;
        this.manufacturerService = manufacturerService;
    }

    @Transactional(readOnly = true)
    public Page<CarDto> search(Optional<String> vin, Optional<String> model, Optional<String> manufacturerName, Optional<Integer> yearMin, Optional<Integer> yearMax, Optional<java.math.BigDecimal> priceMin, Optional<java.math.BigDecimal> priceMax, Optional<String> status, Pageable pageable) {
        Specification<Car> spec = Specification.where(null)
            .and(CarSpecifications.hasVinLike(vin.orElse(null)))
            .and(CarSpecifications.hasModelLike(model.orElse(null)))
            .and(CarSpecifications.byManufacturerName(manufacturerName.orElse(null)))
            .and(CarSpecifications.yearBetween(yearMin.orElse(null), yearMax.orElse(null)))
            .and(CarSpecifications.priceBetween(priceMin.orElse(null), priceMax.orElse(null)))
            .and(CarSpecifications.withStatus(status.map(s -> Car.Status.valueOf(s)).orElse(null)));

        return carRepository.findAll(spec, pageable).map(carMapper::toDto);
    }

    @Transactional
    public CarDto create(CarCreateRequest request) {
        if (carRepository.existsByVin(request.getVin())) {
            throw new ConflictException("VIN already exists");
        }
        Manufacturer manufacturer = manufacturerService.getEntity(request.getManufacturerId());
        Car entity = carMapper.fromCreate(request, manufacturer);
        return carMapper.toDto(carRepository.save(entity));
    }

    @Transactional(readOnly = true)
    public Car getEntity(Long id) {
        return carRepository.findById(id).orElseThrow(() -> new NotFoundException("Car not found"));
    }

    @Transactional
    public CarDto update(Long id, CarUpdateRequest request) {
        Car car = getEntity(id);
        if (request.getColor() != null) car.setColor(request.getColor());
        if (request.getMileage() != null) car.setMileage(request.getMileage());
        if (request.getStatus() != null) car.setStatus(Car.Status.valueOf(request.getStatus()));
        if (request.getPrice() != null) car.setPrice(request.getPrice());
        return carMapper.toDto(carRepository.save(car));
    }

    @Transactional
    public void delete(Long id) {
        Car car = getEntity(id);
        carRepository.delete(car);
    }
}
