package com.example.controller;

import com.example.dto.CarRequestDto;
import com.example.dto.CarResponseDto;
import com.example.entity.Car;
import com.example.mapper.CarMapper;
import com.example.entity.Person;
import com.example.repository.PersonRepository;
import com.example.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cars")
@RequiredArgsConstructor
public class CarController {
    private final CarService service;
    private final PersonRepository personRepository;
    private final CarMapper carMapper;

    @PostMapping
    public CarResponseDto create(@RequestBody CarRequestDto dto) {
        Person person = personRepository.findById(dto.getPersonId())
                .orElseThrow();
        Car car = carMapper.toEntity(dto);
        car.setPerson(person);
        return carMapper.toDto(service.create(car));
    }
    @GetMapping
    public List<CarResponseDto> getAllCars() {
        return service.getAllCars();
    }
    @GetMapping("/{id}")
    public CarResponseDto getCarById(@PathVariable Long id) {
        return service.getCarById(id);
    }
    @PutMapping("/{id}")
    public CarResponseDto update(@PathVariable Long id, @RequestBody CarRequestDto dto) {
        Person person = personRepository.findById(dto.getPersonId())
                .orElseThrow();
        Car car = carMapper.toEntity(dto);
        car.setPerson(person);
        return carMapper.toDto(service.update(id, car));
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
