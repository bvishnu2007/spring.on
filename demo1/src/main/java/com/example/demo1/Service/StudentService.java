package com.example.demo1.Service;
import java.util.List;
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
public List<StudentEntity>getAllStud(){
        return dao.getallStudents();
    } 
    public StudentEntity getStudById(int Id){
        return dao.getStudentById(Id);
    }
    public void deleteStudbyid(int id){
      dao.deleteStudent(id);
 
   }
   public StudentEntity updateStud(int id ,StudentEntity student){
    return dao.updateStudent(id, student);
   }
}
