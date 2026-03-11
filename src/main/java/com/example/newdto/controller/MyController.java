package com.example.newdto.controller;

import com.example.newdto.dto.StudentDto;
import com.example.newdto.entity.Student;
import com.example.newdto.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class MyController {

    @Autowired
    private StudentService studentService;

    @Value("${spring.datasource.username}")
    private String d;

    private String database;
    @PostMapping("/addstudent")
    public Student addStudent(@RequestBody Student student)
    {
        return studentService.addStudent(student);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable("id") Long id)
    {
        System.out.println("Get api called");
        StudentDto studentDto = studentService.getStudent(id);
        System.out.println("==============="+d);
        return new ResponseEntity<StudentDto>(studentDto, HttpStatus.OK);

    }
}
