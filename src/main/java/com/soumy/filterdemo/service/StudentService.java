package com.soumy.filterdemo.service;

import com.soumy.filterdemo.dto.Student;
import com.soumy.filterdemo.dto.StudentResponseDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public  StudentResponseDto createStudent(Student student) {
        StudentResponseDto  studentResponseDto = new StudentResponseDto();

        studentResponseDto.setName(student.getName());
        studentResponseDto.setMessage("Student is saved successfully");


        return studentResponseDto;


    }
}
