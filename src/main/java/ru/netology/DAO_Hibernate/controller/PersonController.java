package ru.netology.DAO_Hibernate.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.DAO_Hibernate.entity.PersonEntity;
import ru.netology.DAO_Hibernate.service.PersonService;

import java.util.List;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @GetMapping("/by-city")
    public ResponseEntity<List<PersonEntity>> getPersonsByCity(@RequestParam String city) {
        List<PersonEntity> result = personService.getPersonsByCity(city);
        if (result.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/below-age")
    public ResponseEntity<List<PersonEntity>> getPersonsBelowAge(@RequestParam int age) {
        List<PersonEntity> result = personService.getPersonsBelowAge(age);
        if (result.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/by-name-surname")
    public ResponseEntity<PersonEntity> getPersonByNameAndSurname(@RequestParam String name,
                                                                  @RequestParam String surname) {
        return personService.getPersonByNameAndSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
