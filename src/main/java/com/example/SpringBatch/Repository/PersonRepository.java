package com.example.SpringBatch.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringBatch.Entity.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long>{

}
