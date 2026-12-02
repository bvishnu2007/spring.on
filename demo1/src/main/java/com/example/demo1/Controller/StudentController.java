
package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo1.Model.StudentEntity;
import com.example.demo1.Service.StudentService;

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

    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity name) {
        return service.adddStudent(name);
    }
}
