package org.example.usrmsapp.service;

import org.example.usrmsapp.dto.StudentRequest;
import org.example.usrmsapp.dto.StudentResponse;

import java.util.List;

public interface StudentService {
    List<StudentResponse> getAllStudentsSortedByLastName();
    List<StudentResponse> getHonorRollStudents();
    StudentResponse registerStudent(Long courseId, StudentRequest studentRequest);
}
