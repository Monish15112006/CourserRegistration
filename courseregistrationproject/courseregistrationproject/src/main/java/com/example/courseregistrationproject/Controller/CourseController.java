package com.example.courseregistrationproject.Controller;
import com.example.courseregistrationproject.Model.Registration;
import com.example.courseregistrationproject.Model.Course;
import com.example.courseregistrationproject.Service.CourseService;
import com.example.courseregistrationproject.Service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {

    @Autowired
    CourseService courseService;

    @Autowired
    RegistrationService registrationService;

    @GetMapping("/course")
    public List<Course> getcourse() {
        return courseService.getCourse();
    }
    @GetMapping("/registered")
    public List<Registration> registeredmembers() {
        return registrationService.getregistered();
    }

    @PostMapping("/addstudent")
    public String addStudent(@RequestBody Registration newregistration){
        return registrationService.addstudent(newregistration);
    }

    @DeleteMapping("/removestudent/{id}")
    public String removeStudent(@PathVariable int id){
        return registrationService.removestudent(id);
    }


}
