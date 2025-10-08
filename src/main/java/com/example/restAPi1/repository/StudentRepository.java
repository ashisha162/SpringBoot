package com.example.restAPi1.repository;


import com.example.restAPi1.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;



//repository package is used for any type of chages in the database
//It is of interface type and that is why we need to extends the JpaResosity and we also need to pass the
//the name of the entity and the datatypes of the Id
//Once JpaRepository is extends , able to used the all teh listed properties of the JpaRepository(All methods so teh Jpa )
public interface StudentRepository extends JpaRepository<Student, Long> {






}
