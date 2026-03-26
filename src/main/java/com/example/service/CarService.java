package com.example.service;

import com.example.dto.CarResponseDto;
import com.example.entity.Car;
import com.example.repository.CarRepository;
import  com.example.mapper.CarMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository repository;
    private final CarMapper mapper;
    public Car create(Car car) {
        return repository.save(car);
    }
    public List<CarResponseDto> getAllCars() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }
    public CarResponseDto getCarById(Long id) {
        return mapper.toDto(getCar(id));
    }
    public Car update(Long id, Car newCar) {
        Car existing = getCar(id);
        existing.setBrand(newCar.getBrand());
        existing.setModel(newCar.getModel());
        existing.setYear(newCar.getYear());
        existing.setPerson(newCar.getPerson());
        return repository.save(existing);
    }
    public void delete(Long id) {
        repository.delete(getCar(id));
    }
    private Car getCar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
    }

}


