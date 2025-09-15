package com.example.RegistrationPage_Using_SpringBoot.Controller;

import com.example.RegistrationPage_Using_SpringBoot.Model.StudentCourseRegistration_data;
import com.example.RegistrationPage_Using_SpringBoot.Service.CourseService;
import com.example.RegistrationPage_Using_SpringBoot.Service.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class StudentCourseController {

    @Autowired
    StudentCourseService service;

    @PostMapping("/register/student")
    public String Newcourseregister(@RequestParam("name") String name,
                             @RequestParam("depart") String depart,
                             @RequestParam("CourseName") String CourseName){

        service.addnewstd(name,depart, CourseName);
        return "Congrats"+ name + "Successfully Registered for "+CourseName+"...";

    }

    @GetMapping("students/registered")
    public List<StudentCourseRegistration_data> getRegisteredStudentNames(){
        return service.getRegisteredStudentNames();
    }

}
