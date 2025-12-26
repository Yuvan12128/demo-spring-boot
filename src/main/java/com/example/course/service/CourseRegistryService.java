package com.example.course.service;

import com.example.course.model.CourseRegistry;
import com.example.course.repository.CourseRegistryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseRegistryService {

    @Autowired
    CourseRegistryRepo courseRegistryRepo;


    public List<CourseRegistry> getCourseRegistryRepo() {
        return courseRegistryRepo.findAll();
    }
    public void enrollCourse(String name, String emailId, String courseName) {

        CourseRegistry cr=new CourseRegistry(name,emailId,courseName);
        courseRegistryRepo.save(cr);
    }
}
