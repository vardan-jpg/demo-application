package com.example.mapper;

import com.example.dto.CarRequestDto;
import com.example.dto.CarResponseDto;
import com.example.dto.PersonResponseDto;
import com.example.entity.Car;
import com.example.entity.Person;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-26T18:29:18+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.6 (Eclipse Adoptium)"
)
@Component
public class CarMapperImpl implements CarMapper {

    @Override
    public Car toEntity(CarRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Car car = new Car();

        car.setBrand( dto.getBrand() );
        car.setModel( dto.getModel() );
        car.setYear( dto.getYear() );

        return car;
    }

    @Override
    public CarResponseDto toDto(Car car) {
        if ( car == null ) {
            return null;
        }

        CarResponseDto carResponseDto = new CarResponseDto();

        carResponseDto.setId( car.getId() );
        carResponseDto.setBrand( car.getBrand() );
        carResponseDto.setModel( car.getModel() );
        carResponseDto.setYear( car.getYear() );
        carResponseDto.setPerson( personToPersonResponseDto( car.getPerson() ) );

        return carResponseDto;
    }

    protected PersonResponseDto personToPersonResponseDto(Person person) {
        if ( person == null ) {
            return null;
        }

        PersonResponseDto personResponseDto = new PersonResponseDto();

        personResponseDto.setId( person.getId() );
        personResponseDto.setName( person.getName() );

        return personResponseDto;
    }
}
