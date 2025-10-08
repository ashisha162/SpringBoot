package com.example.restAPi1.DTOStudent;

import jdk.jfr.DataAmount;

import java.util.ArrayList;
import java.util.List;


public class StudentDTO {

    private long id;
    private String name ;
    private String email;


    public StudentDTO(Long id , String name,String email)
    {
        this.id=id;
        this.name=name;
        this.email=email;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
