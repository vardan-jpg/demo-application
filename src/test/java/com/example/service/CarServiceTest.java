package com.example.service;

import com.example.dto.CarResponseDto;
import com.example.entity.Car;
import com.example.mapper.CarMapper;
import com.example.repository.CarRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarRepository repository;

    @Mock
    private CarMapper mapper;

    @InjectMocks
    private CarService service;

    // ---------------- CREATE ----------------

    @Test
    void shouldCreateCar() {
        Car car = new Car();
        when(repository.save(car)).thenReturn(car);

        Car result = service.create(car);

        assertEquals(car, result);
    }

    // ---------------- GET ALL ----------------

    @Test
    void shouldReturnAllCars() {
        Car car = new Car();
        CarResponseDto dto = new CarResponseDto();

        when(repository.findAll()).thenReturn(List.of(car));
        when(mapper.toDto(car)).thenReturn(dto);

        List<CarResponseDto> result = service.getAllCars();

        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }

    // ---------------- GET BY ID ----------------

    @Test
    void shouldReturnCarById() {
        Car car = new Car();
        CarResponseDto dto = new CarResponseDto();

        when(repository.findById(1L)).thenReturn(Optional.of(car));
        when(mapper.toDto(car)).thenReturn(dto);

        CarResponseDto result = service.getCarById(1L);

        assertEquals(dto, result);
    }

    @Test
    void shouldThrowException_whenCarNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            service.getCarById(1L);
        });
    }

    // ---------------- UPDATE ----------------

    @Test
    void shouldUpdateCar() {
        Car existing = new Car();
        existing.setBrand("BMW");

        Car newCar = new Car();
        newCar.setBrand("Audi");

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Car result = service.update(1L, newCar);

        assertEquals("Audi", result.getBrand());
    }

    // ---------------- DELETE ----------------

    @Test
    void shouldDeleteCar() {
        Car car = new Car();

        when(repository.findById(1L)).thenReturn(Optional.of(car));

        service.delete(1L);

        verify(repository).delete(car);
    }
}

