package com.example.mapper;

import com.example.dto.PersonRequestDto;
import com.example.dto.PersonResponseDto;
import com.example.entity.Person;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-26T18:29:18+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.6 (Eclipse Adoptium)"
)
@Component
public class PersonMapperImpl implements PersonMapper {

    @Override
    public Person toEntity(PersonRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Person person = new Person();

        person.setName( dto.getName() );

        return person;
    }

    @Override
    public PersonResponseDto toDto(Person person) {
        if ( person == null ) {
            return null;
        }

        PersonResponseDto personResponseDto = new PersonResponseDto();

        personResponseDto.setId( person.getId() );
        personResponseDto.setName( person.getName() );

        return personResponseDto;
    }
}
