package com.example.RegistrationPage_Using_SpringBoot.Service;

import com.example.RegistrationPage_Using_SpringBoot.Model.StudentCourseRegistration_data;
import com.example.RegistrationPage_Using_SpringBoot.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentCourseService {

    @Autowired
    StudentRepo database;

    public List<StudentCourseRegistration_data> getRegisteredStudentNames() {
        return database.findAll();
    }

    public void addnewstd(String name, String depart, String courseName) {
          database.save(new StudentCourseRegistration_data(courseName,depart,name));
    }

}
