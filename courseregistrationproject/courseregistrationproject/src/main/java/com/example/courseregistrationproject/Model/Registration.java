package com.example.courseregistrationproject.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String username;
    String usermail;
    String coursename;

    public Registration(String username, String usermail, String coursename) {
        this.username = username;
        this.usermail = usermail;
        this.coursename = coursename;
    }

}
