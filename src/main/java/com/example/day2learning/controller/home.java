package com.example.day2learning.controller;

import com.example.day2learning.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
@RestController
public class home {

    @GetMapping("/")
   public ArrayList<StudentModel> getStudent(){
        ArrayList<StudentModel> student=new ArrayList<>();
//        StudentModel student=new StudentModel(1,"Tushar","abc@gmail.com");
        student.add(new StudentModel(1,"Tushar","sbdfxb @gmail.com"));
        student.add(new StudentModel(2,"ram","xgbtnb@gmail.com"));
        student.add(new StudentModel(3,"shyam","xbgfvbb@gmail.com"));
        student.add(new StudentModel(4,"rohan","zdhfbgf@gmail.com"));
        student.add(new StudentModel(5,"sohan","abfdtgdsx@gmail.com"));
        return student;
    }
}
