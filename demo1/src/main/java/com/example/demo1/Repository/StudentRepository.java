package com.example.demo1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo1.Model.StudentEntity;

public interface  StudentRepository  extends JpaRepository<StudentEntity,Integer>{
    
    
}
