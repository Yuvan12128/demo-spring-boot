package com.example.course.controller;

import com.example.course.model.Course;
import com.example.course.model.CourseRegistry;
import com.example.course.service.CourseRegistryService;
import com.example.course.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    @Autowired
    CourseService courseService;

    @Autowired
    CourseRegistryService courseRegistryService;

    @GetMapping("courses")
    public List<Course> availableCourse(){
       return courseService.availableCourse();

    }

    @GetMapping("courses/enrolled")
    public List<CourseRegistry> enrolledStudents(){
        return courseRegistryService.getCourseRegistryRepo();
    }

    @PostMapping("courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                               @RequestParam("emailId") String emailId,
                               @RequestParam("courseName") String courseName
    ){
        courseRegistryService.enrollCourse(name,emailId,courseName);

     return "successfully "+ name;
    }

}
