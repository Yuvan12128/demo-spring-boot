package com.example.course.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class CourseRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    private String emailId;
    private String courseName;

    public CourseRegistry(String emailId, String courseName, String name) {
        this.emailId = emailId;
        this.courseName = courseName;
        this.name = name;
    }

    public CourseRegistry() {
    }
}
