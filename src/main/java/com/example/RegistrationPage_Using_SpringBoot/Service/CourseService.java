package com.example.RegistrationPage_Using_SpringBoot.Service;

import com.example.RegistrationPage_Using_SpringBoot.Model.CourseRegister;
import com.example.RegistrationPage_Using_SpringBoot.Repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    CourseRepo repo;

    public List<CourseRegister> getAllcourse() {
         return repo.findAll();
    }
}
