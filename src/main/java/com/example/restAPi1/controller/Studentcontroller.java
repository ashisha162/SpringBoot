package com.example.restAPi1.controller;


import com.example.restAPi1.DTOStudent.StudentDTO;
import com.example.restAPi1.entity.Student;
import com.example.restAPi1.repository.StudentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class Studentcontroller {

    private final StudentRepository studentRepository;

    public Studentcontroller(StudentRepository studentRepository)
    {
        this.studentRepository=studentRepository;
    }

    @GetMapping("/student")
    public List<Student> getStudent()
    {

        return studentRepository.findAll();
    }

   @GetMapping("/student/{id}")
    public StudentDTO getStudent1()
   {
       return new StudentDTO(27L,"Kumar","kuamr121@gmial.com");
   }



}
