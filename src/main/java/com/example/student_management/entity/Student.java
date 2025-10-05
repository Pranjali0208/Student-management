package com.example.student_management.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private int marks;
    private String course;

    public Long getId() {
        return id;
    }

    private void setid(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name=name;
    }
    public String  getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public int getMarks(){return marks;}
    public void setMarks(int marks){this.marks=marks;}

    public String getCourse(){ return course;}
    public void setCourse(String course){this.course=course;}


}