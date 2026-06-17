package org.example.usrmsapp.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.usrmsapp.dto.StudentRequest;
import org.example.usrmsapp.dto.StudentResponse;
import org.example.usrmsapp.exception.ResourceNotFoundException;
import org.example.usrmsapp.mapper.StudentMapper;
import org.example.usrmsapp.model.Course;
import org.example.usrmsapp.model.Student;
import org.example.usrmsapp.repository.CourseRepository;
import org.example.usrmsapp.repository.StudentRepository;
import org.example.usrmsapp.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudentsSortedByLastName() {
        return studentRepository.findAllStudentsWithCoursesSortedByLastName()
                .stream()
                .map(studentMapper::toStudentResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getHonorRollStudents() {
        return studentRepository.findAllHonorRollStudents()
                .stream()
                .map(studentMapper::toStudentResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StudentResponse registerStudent(Long courseId, StudentRequest studentRequest) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));

        Student student = studentMapper.toStudentEntity(studentRequest);
        
        student = studentRepository.save(student);

        if (student.getEnrolledCourses() == null) {
            student.setEnrolledCourses(new HashSet<>());
        }
        student.getEnrolledCourses().add(course);

        student = studentRepository.save(student);

        return studentMapper.toStudentResponse(student);
    }
}
