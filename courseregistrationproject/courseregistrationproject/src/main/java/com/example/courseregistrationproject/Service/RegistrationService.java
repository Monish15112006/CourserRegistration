package com.example.courseregistrationproject.Service;

import com.example.courseregistrationproject.Model.Registration;
import com.example.courseregistrationproject.Repository.RegisterationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {
      @Autowired
      RegisterationRepo registerationRepo;

      public List<Registration> getregistered(){
          return registerationRepo.findAll();
      }

      public String addstudent(Registration newregistration){
            registerationRepo.save(newregistration);
            return"Registration Success";
      }

      public String removestudent(int id){
          registerationRepo.deleteById(id);
          return"Registration Success";
      }
}
