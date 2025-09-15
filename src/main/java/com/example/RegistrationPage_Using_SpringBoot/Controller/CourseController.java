package com.example.RegistrationPage_Using_SpringBoot.Controller;

import com.example.RegistrationPage_Using_SpringBoot.Model.CourseRegister;
import com.example.RegistrationPage_Using_SpringBoot.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")

public class CourseController {

    @Autowired
    CourseService service;

    @GetMapping("students/courses")
    public List<CourseRegister> getAllcourses(){
        return service.getAllcourse();
    }
}
