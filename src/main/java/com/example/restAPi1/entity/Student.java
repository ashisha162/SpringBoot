package com.example.restAPi1.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import jakarta.persistence.Entity; // ✅ for Spring Boot 3.x
// or
 // ✅ for Spring Boot 2.x

@Entity
public class Student {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long Id;

private String name;
private String email;




}
