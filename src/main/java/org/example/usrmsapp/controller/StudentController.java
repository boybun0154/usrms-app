package org.example.usrmsapp.controller;

import lombok.RequiredArgsConstructor;
import org.example.usrmsapp.dto.StudentRequest;
import org.example.usrmsapp.dto.StudentResponse;
import org.example.usrmsapp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudentsSortedByLastName();
    }

    @GetMapping("/honor-roll")
    public List<StudentResponse> getHonorRollStudents() {
        return studentService.getHonorRollStudents();
    }

    @PostMapping
    public ResponseEntity<StudentResponse> registerStudent(@RequestParam Long courseId, @Valid @RequestBody StudentRequest studentRequest) {
        StudentResponse createdStudent = studentService.registerStudent(courseId, studentRequest);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
    }
}
