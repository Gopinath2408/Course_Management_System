package com.example.RegistrationPage_Using_SpringBoot.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Entity
@Data   // generates getters, setters, toString, equals, hashCode
@AllArgsConstructor
@NoArgsConstructor   // ✅ REQUIRED by JPA
public class StudentCourseRegistration_data {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rno;
    private String name;
    private String depart;
    private String CourseName;

    public StudentCourseRegistration_data(String courseName, String depart, String name) {
        CourseName = courseName;
        this.depart = depart;
        this.name = name;
    }


}
