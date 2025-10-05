package com.example.student_management.controller;

import com.example.student_management.entity.Student;
import com.example.student_management.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. Show all students
    @GetMapping("/")
    public String viewHomePage(Model model){
        model.addAttribute("students", studentService.getAllStudents());
        return "index"; // renders index.html
    }

    // 2. Show form to add a new student
    @GetMapping("/add")
    public String addStudentForm(Model model){
        model.addAttribute("student", new Student());
        return "add-student"; // renders add-student.html
    }

    // 3. Save new student
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        return "redirect:/";
    }

    // 4. Show form to edit an existing student
    @GetMapping("/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model){
        model.addAttribute("student", studentService.getStudentById(id));
        return "edit-student";
    }

    // 5. Update student record
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute("student") Student student){
        Student existingStudent = studentService.getStudentById(id);
        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setMarks(student.getMarks());

        studentService.saveStudent(existingStudent);
        return "redirect:/";
    }

    // 6. Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return "redirect:/";
    }
}
