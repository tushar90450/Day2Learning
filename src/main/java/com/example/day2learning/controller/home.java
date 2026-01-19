package com.example.day2learning.controller;

import com.example.day2learning.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class home {

    @GetMapping("/")
   public StudentModel getStudent(){
        StudentModel student=new StudentModel(1,"Tushar","abc@gmail.com");
        return student;
    }
}
