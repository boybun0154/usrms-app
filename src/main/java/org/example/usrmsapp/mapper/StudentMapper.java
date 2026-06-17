package org.example.usrmsapp.mapper;

import org.example.usrmsapp.dto.CourseResponse;
import org.example.usrmsapp.dto.StudentRequest;
import org.example.usrmsapp.dto.StudentResponse;
import org.example.usrmsapp.model.Course;
import org.example.usrmsapp.model.Student;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class StudentMapper {

    public Student toStudentEntity(StudentRequest request) {
        if (request == null) {
            return null;
        }

        Student student = new Student();
        student.setMatricNumber(request.matricNumber());
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setDateOfAdmission(request.dateOfAdmission());

        return student;
    }

    public StudentResponse toStudentResponse(Student student) {
        if (student == null) {
            return null;
        }

        Set<CourseResponse> courseResponses = student.getEnrolledCourses() == null 
                ? Collections.emptySet() 
                : student.getEnrolledCourses().stream()
                    .map(this::toCourseResponse)
                    .collect(Collectors.toSet());

        int totalCreditScore = courseResponses.stream()
                .mapToInt(CourseResponse::creditScore)
                .sum();

        return StudentResponse.builder()
                .studentId(student.getStudentId())
                .matricNumber(student.getMatricNumber())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .dateOfAdmission(student.getDateOfAdmission())
                .enrolledCourses(courseResponses)
                .totalCreditScore(totalCreditScore)
                .build();
    }

    public CourseResponse toCourseResponse(Course course) {
        if (course == null) {
            return null;
        }

        return CourseResponse.builder()
                .courseId(course.getCourseId())
                .courseCode(course.getCourseCode())
                .courseName(course.getCourseName())
                .creditScore(course.getCreditScore())
                .build();
    }
}
