package com.example.RegistrationPage_Using_SpringBoot.Repository;

import com.example.RegistrationPage_Using_SpringBoot.Model.StudentCourseRegistration_data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<StudentCourseRegistration_data,Integer> {
}
