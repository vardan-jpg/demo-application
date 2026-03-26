package com.example.service;

import com.example.entity.Person;
import com.example.repository.PersonRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PersonService {
    private final PersonRepository repository;
    private Person getPerson(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with id: " + id));
    }
    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }
    public Person create(Person person) {
        return repository.save(person);
    }
    public List<Person> getAll() {
        return repository.findAll();
    }
    public Person update(Long id, Person newPerson) {
        Person existing = getPerson(id);
        existing.setName(newPerson.getName());
        return repository.save(existing);
    }
    public void delete(Long id) {
        Person person = getPerson(id);
        repository.delete(person);
    }
}
