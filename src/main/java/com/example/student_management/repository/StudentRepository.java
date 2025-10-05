package com.example.student_management.repository;
import com.example.student_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
    //This file acts as the Data Access Layer.
    //we dont need to write anything here for basic CRUD
    //JpaRepository provides methods like:
    /* save(),findAll(),findById(),deleteById()*/

}
