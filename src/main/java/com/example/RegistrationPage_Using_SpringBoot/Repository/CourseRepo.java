package com.example.RegistrationPage_Using_SpringBoot.Repository;

import com.example.RegistrationPage_Using_SpringBoot.Model.CourseRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<CourseRegister,Integer> {
}
