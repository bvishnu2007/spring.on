package com.example.demo1.DAO;
import java.util.List;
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
    public List<StudentEntity>getallStudents(){
        return repository.findAll();
    } 
    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }
    public void  deleteStudent(int id){
        repository.deleteById(id);}

        public StudentEntity updateStudent(int id,StudentEntity student){
            StudentEntity oldData=repository.findById(id).orElseThrow();
            oldData.setName(student.getName());
            oldData.setDepartment(student.getDepartment());
            oldData.setAge(student.getAge());

            return repository.save(oldData);
        }
    }

