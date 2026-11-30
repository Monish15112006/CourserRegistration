package com.example.courseregistrationproject.Repository;


import com.example.courseregistrationproject.Model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegisterationRepo extends JpaRepository<Registration,Integer> {

}
