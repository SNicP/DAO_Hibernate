package ru.netology.DAO_Hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.DAO_Hibernate.entity.PersonEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

    List<PersonEntity> findByCityOfLiving(String city);

    List<PersonEntity> findByAgeLessThanOrderByAgeAsc(int age);

    Optional<PersonEntity> findByNameAndSurname(String name, String surname);
}
