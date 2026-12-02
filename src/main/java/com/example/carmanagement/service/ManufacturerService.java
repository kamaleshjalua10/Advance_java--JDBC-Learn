package com.example.carmanagement.service;

import com.example.carmanagement.dto.ManufacturerCreateRequest;
import com.example.carmanagement.dto.ManufacturerDto;
import com.example.carmanagement.exception.ConflictException;
import com.example.carmanagement.exception.NotFoundException;
import com.example.carmanagement.mapper.ManufacturerMapper;
import com.example.carmanagement.model.Manufacturer;
import com.example.carmanagement.repository.ManufacturerRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ManufacturerService {
    private final ManufacturerRepository manufacturerRepository;
    private final ManufacturerMapper manufacturerMapper;

    public ManufacturerService(ManufacturerRepository manufacturerRepository, ManufacturerMapper manufacturerMapper) {
        this.manufacturerRepository = manufacturerRepository;
        this.manufacturerMapper = manufacturerMapper;
    }

    @Transactional(readOnly = true)
    public List<ManufacturerDto> listAll() {
        return manufacturerRepository.findAll().stream().map(manufacturerMapper::toDto).toList();
    }

    @Transactional
    public ManufacturerDto create(ManufacturerCreateRequest request) {
        if (manufacturerRepository.existsByNameIgnoreCase(request.getName())) {
            throw new ConflictException("Manufacturer name already exists");
        }
        Manufacturer entity = manufacturerMapper.fromCreate(request);
        Manufacturer saved = manufacturerRepository.save(entity);
        return manufacturerMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public Manufacturer getEntity(Long id) {
        return manufacturerRepository.findById(id).orElseThrow(() -> new NotFoundException("Manufacturer not found"));
    }
}
