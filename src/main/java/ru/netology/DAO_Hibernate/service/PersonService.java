package ru.netology.DAO_Hibernate.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.DAO_Hibernate.entity.PersonEntity;
import ru.netology.DAO_Hibernate.repository.PersonRepository;

import java.util.List;

@Service
public class PersonService {
    private final PersonRepository personRepository;

    @Autowired
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<PersonEntity> getPersonsByCity(String city) {
        return personRepository.getPersonsByCity(city);
    }

}
