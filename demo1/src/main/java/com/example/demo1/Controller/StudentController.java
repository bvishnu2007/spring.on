
package com.example.demo1.Controller;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo1.Model.StudentEntity;
import com.example.demo1.Service.StudentService;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin (origins= "*")
@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public String name() {
        return "Hello World";
    }

    @PostMapping("/add")
    public StudentEntity addStudent(@RequestBody StudentEntity name) {
        return service.adddStudent(name);
    }
    @GetMapping ("/getstud")
    public List<StudentEntity>getStud(){
        return service.getAllStud();
    }
    @GetMapping("/getid")
    public StudentEntity getbyId(@PathVariable int id){
        return service.getStudById(id);
    }
    @DeleteMapping ("/delete/{id}")
    public String deleteStud(@PathVariable int id){
        try{
            service.deleteStudbyid(id);
            return "deleted";
            }catch(Exception e){
                return "error";
            }
            
    }
    @PutMapping("update/{id}")
    public StudentEntity updateStud(@PathVariable int id,
                         @RequestBody StudentEntity student){

return service.updateStud(id, student);
    }
    }
     

