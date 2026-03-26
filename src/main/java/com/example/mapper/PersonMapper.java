package com.example.mapper;

import com.example.dto.PersonRequestDto;
import com.example.dto.PersonResponseDto;
import com.example.entity.Person;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonMapper {
    Person toEntity(PersonRequestDto dto);
    PersonResponseDto toDto(Person person);
}