package com.example.student_management.service;

import com.example.student_management.entity.Student;
import com.example.student_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
// Marks this class as a Service Layer Bean.
public class StudentService {

    @Autowired
    // tells Spring to inject an instance of StudentRepository into our service.
    private StudentRepository studentRepository;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Save a new student or update an existing one
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get a single student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Delete a student by Id
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
