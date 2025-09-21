package ru.netology.DAO_Hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.netology.DAO_Hibernate.entity.PersonEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

    @Query("SELECT p FROM PersonEntity p WHERE p.cityOfLiving = :city")
    List<PersonEntity> findByCityOfLiving(@Param("city") String city);

    @Query("SELECT p FROM PersonEntity p WHERE p.age < :age ORDER BY p.age ASC")
    List<PersonEntity> findByAgeLessThanOrderByAgeAsc(@Param("age") int age);

    @Query("SELECT p FROM PersonEntity p WHERE p.name = :name AND p.surname = :surname")
    Optional<PersonEntity> findByNameAndSurname(@Param("name") String name, @Param("surname") String surname);
}
