package com.example.courseregistrationproject.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int courseid;
    String coursename;
    String duration;
    String Staffname;


    public Course(String coursename, String duration, String Staffname) {
        this.coursename = coursename;
        this.duration = duration;
        this.Staffname = Staffname;
    }
}
