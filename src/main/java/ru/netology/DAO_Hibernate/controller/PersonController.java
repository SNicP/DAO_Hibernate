package ru.netology.DAO_Hibernate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.DAO_Hibernate.entity.PersonEntity;
import ru.netology.DAO_Hibernate.service.PersonService;

import java.util.List;

@RestController
public class PersonController {

    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/persons/by-city")
    public List<PersonEntity> getPersonsByCity(@RequestParam String city) {
        return personService.getPersonsByCity(city);
    }

}
