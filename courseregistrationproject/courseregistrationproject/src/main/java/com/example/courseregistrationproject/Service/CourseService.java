package com.example.courseregistrationproject.Service;

import com.example.courseregistrationproject.Model.Course;
import com.example.courseregistrationproject.Repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    public List<Course> getCourse(){
        return courseRepo.findAll();
    }
}
