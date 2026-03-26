package com.example.controller;

import com.example.dto.PersonRequestDto;
import com.example.dto.PersonResponseDto;
import com.example.entity.Person;
import com.example.mapper.PersonMapper;
import com.example.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/persons")
@RequiredArgsConstructor
public class PersonController {
    private final PersonService service;
    private final PersonMapper personMapper;
    @PostMapping
    public PersonResponseDto create(@RequestBody PersonRequestDto dto){
        Person person = personMapper.toEntity(dto);
        return personMapper.toDto(service.create(person));
    }
    @GetMapping
    public List<PersonResponseDto> getAll() {
        return service.getAll()
                .stream()
                .map(personMapper::toDto)
                .toList();
    }
    @PutMapping("/{id}")
    public PersonResponseDto update(@PathVariable Long id,
                                    @RequestBody PersonRequestDto dto) {
        Person person = personMapper.toEntity(dto);
        return personMapper.toDto(service.update(id, person));
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

