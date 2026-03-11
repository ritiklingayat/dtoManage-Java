package com.example.newdto.service;

import com.example.newdto.dto.StudentDto;
import com.example.newdto.entity.Student;

public interface StudentService {
   public  Student addStudent(Student student);

   public  StudentDto getStudent(Long id);
}