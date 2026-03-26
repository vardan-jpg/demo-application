package com.example.mapper;

import com.example.dto.CarRequestDto;
import com.example.dto.CarResponseDto;
import com.example.entity.Car;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CarMapper {
    Car toEntity(CarRequestDto dto);
    CarResponseDto toDto(Car car);
}
