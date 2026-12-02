package com.example.demo1.DAO;

import org.springframework.stereotype.Component;

import com.example.demo1.Model.StudentEntity;
import com.example.demo1.Repository.StudentRepository;

@Component 

public class StudentDAO {
    private StudentRepository repository;
    public StudentDAO(StudentRepository repository){
        this.repository=repository;
    }
    public StudentEntity saveStudent(StudentEntity student)
    {
        return repository.save(student);
    }
}
