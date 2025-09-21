package ru.netology.DAO_Hibernate.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.DAO_Hibernate.entity.PersonEntity;
import ru.netology.DAO_Hibernate.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;

    public List<PersonEntity> getPersonsByCity(String city) {
        return personRepository.findByCityOfLiving(city);
    }

    public List<PersonEntity> getPersonsBelowAge(int age) {
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    public Optional<PersonEntity> getPersonByNameAndSurname(String name, String surname) {
        return personRepository.findByNameAndSurname(name, surname);
    }
}
