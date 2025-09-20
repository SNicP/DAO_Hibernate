package ru.netology.DAO_Hibernate.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.netology.DAO_Hibernate.entity.PersonEntity;

import java.util.List;

@Repository
@Transactional(readOnly = true)
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<PersonEntity> getPersonsByCity(String city) {
        String hql = "from PersonEntity p where p.city_of_living = :city";
        TypedQuery<PersonEntity> query = entityManager.createQuery(hql, PersonEntity.class);
        query.setParameter("city", city);
        return query.getResultList();
    }

    @Transactional
    public void save(PersonEntity person) {
        entityManager.persist(person);
    }

    @Transactional
    public PersonEntity findById(Long id) {
        return entityManager.find(PersonEntity.class, id);
    }

    @Transactional
    public void update(PersonEntity person) {
        entityManager.merge(person);
    }

    @Transactional
    public void delete(PersonEntity person) {
        entityManager.remove(entityManager.contains(person) ? person : entityManager.merge(person));
    }

}
