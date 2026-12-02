package com.example.demo1.Service;

import org.springframework.stereotype.Service;

import com.example.demo1.DAO.StudentDAO;
import com.example.demo1.Model.StudentEntity;

@Service 
public class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao=dao;

    }
    public StudentEntity adddStudent(StudentEntity student)
{
    return dao.saveStudent(student);
}    
}
