package com.example.course.service;

import com.example.course.CourseApplication;
import com.example.course.model.Course;
import com.example.course.model.CourseRegistry;
import com.example.course.repository.CourseRegistryRepo;
import com.example.course.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;


    public List<Course> availableCourse() {
        return courseRepo.findAll();
    }


}
