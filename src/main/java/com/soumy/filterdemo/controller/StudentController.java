package com.soumy.filterdemo.controller;

import com.soumy.filterdemo.dto.Student;
import com.soumy.filterdemo.dto.StudentResponseDto;
import com.soumy.filterdemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody Student student) {
        StudentResponseDto  studentResponseDto = studentService.createStudent(student);

        return ResponseEntity.ok(studentResponseDto);
    }
}
