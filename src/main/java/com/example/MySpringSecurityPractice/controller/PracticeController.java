package com.example.MySpringSecurityPractice.controller;

import com.example.MySpringSecurityPractice.model.Teacher;
import com.example.MySpringSecurityPractice.repo.TeacherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeController {
    @Autowired
    TeacherRepo repo;
    @GetMapping("practice")
    private String practice(){
        return "Practice";
    }
    @PostMapping("signup")
    public Teacher addTeacher(@RequestBody Teacher teacher){
        System.out.println("In Controller");
        return repo.save(teacher);
    }
}
