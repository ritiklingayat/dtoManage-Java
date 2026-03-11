package com.example.newdto.service;

import com.example.newdto.dto.StudentDto;
import com.example.newdto.entity.Student;
import com.example.newdto.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImp implements StudentService{

    @Autowired
    private StudentRepo studentRepo;


    @Override
    public Student addStudent(Student student) {
       return studentRepo.save(student);
    }

    @Override
    public StudentDto getStudent(Long id) {
        Student student = studentRepo.findById(id).get();
        StudentDto studentDto = new StudentDto();
        studentDto.setName(student.getName());
        studentDto.setSurname(student.getSurname());
        studentDto.setId(student.getId());
        return studentDto;
    }
}
