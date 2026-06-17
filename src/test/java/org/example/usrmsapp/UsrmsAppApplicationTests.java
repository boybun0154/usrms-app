package org.example.usrmsapp;

import org.example.usrmsapp.controller.StudentController;
import org.example.usrmsapp.dto.StudentRequest;
import org.example.usrmsapp.dto.StudentResponse;
import org.example.usrmsapp.repository.CourseRepository;
import org.example.usrmsapp.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class UsrmsAppApplicationTests {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentController studentController;

    @Autowired
    private jakarta.validation.Validator validator;

    @Test
    @Transactional
    void testDataInitialization() {
        assertEquals(3, courseRepository.count(), "Should have 3 courses loaded");
        assertEquals(4, studentRepository.count(), "Should have 4 students loaded");

        var student1 = studentRepository.findById(1L).orElseThrow();
        assertEquals("Jennifer", student1.getFirstName());
        assertEquals(2, student1.getEnrolledCourses().size(), "Jennifer should be enrolled in 2 courses");

        var student3 = studentRepository.findById(3L).orElseThrow();
        assertEquals("Ali", student3.getFirstName());
        assertEquals(3, student3.getEnrolledCourses().size(), "Ali should be enrolled in 3 courses");

        var course1 = courseRepository.findById(1L).orElseThrow();
        assertEquals("Pure Mathematics", course1.getCourseName());
        assertEquals(2, course1.getEnrolledStudents().size(), "Pure Mathematics should have 2 enrolled students");
    }

    @Test
    @Transactional
    void testGetAllStudentsEndpoint() {
        List<StudentResponse> students = studentController.getAllStudents();
        assertEquals(4, students.size());

        // Verify ordering by last name ASC: Brown, McCoist, Washington, White
        assertEquals("Brown", students.get(0).lastName());
        assertEquals("Ben", students.get(0).firstName());
        assertEquals(6, students.get(0).totalCreditScore());

        assertEquals("McCoist", students.get(1).lastName());
        assertEquals("Ali", students.get(1).firstName());
        assertEquals(13, students.get(1).totalCreditScore());

        assertEquals("Washington", students.get(2).lastName());
        assertEquals("Isaiah", students.get(2).firstName());
        assertEquals(2, students.get(2).totalCreditScore());

        assertEquals("White", students.get(3).lastName());
        assertEquals("Jennifer", students.get(3).firstName());
        assertEquals(7, students.get(3).totalCreditScore());
    }

    @Test
    @Transactional
    void testGetHonorRollStudentsEndpoint() {
        List<StudentResponse> students = studentController.getHonorRollStudents();
        // Isaiah Washington (Student 4) only has course 2 (CreditScore 2), so he should not qualify.
        // Qualified students: Ben Brown, Ali McCoist, Jennifer White (3 students total).
        assertEquals(3, students.size(), "Should have exactly 3 Honor Roll students");

        // Verify sorted order (last name ASC): Brown, McCoist, White
        assertEquals("Brown", students.get(0).lastName());
        assertEquals("Ben", students.get(0).firstName());

        assertEquals("McCoist", students.get(1).lastName());
        assertEquals("Ali", students.get(1).firstName());

        assertEquals("White", students.get(2).lastName());
        assertEquals("Jennifer", students.get(2).firstName());
    }

    @Test
    @Transactional
    void testRegisterStudentEndpoint() {
        var studentRequest = new StudentRequest("E776", "Jane", "Dougherty", java.time.LocalDate.of(2026, 6, 15));
        
        // Register the student for course 3
        var response = studentController.registerStudent(3L, studentRequest);
        assertEquals(org.springframework.http.HttpStatus.CREATED, response.getStatusCode());
        
        StudentResponse registered = response.getBody();
        org.junit.jupiter.api.Assertions.assertNotNull(registered);

        // Verify registered student details
        assertEquals(5L, registered.studentId());
        assertEquals("E776", registered.matricNumber());
        assertEquals("Jane", registered.firstName());
        assertEquals("Dougherty", registered.lastName());
        assertEquals(java.time.LocalDate.of(2026, 6, 15), registered.dateOfAdmission());
        
        // Verify course association
        assertEquals(1, registered.enrolledCourses().size());
        var enrolledCourse = registered.enrolledCourses().iterator().next();
        assertEquals(3L, enrolledCourse.courseId());
        assertEquals("CS6011", enrolledCourse.courseCode());
        assertEquals(6, enrolledCourse.creditScore());
        assertEquals(6, registered.totalCreditScore());
    }

    @Test
    void testStudentRequestValidation() {
        // Create an invalid StudentRequest (blank matric number, blank names, null date is fine now)
        var invalidRequest = new StudentRequest("", "   ", "", null);
        
        var violations = validator.validate(invalidRequest);
        
        // We expect violations for matricNumber, firstName, lastName (3 violations)
        org.junit.jupiter.api.Assertions.assertFalse(violations.isEmpty(), "Should have validation errors");
        assertEquals(3, violations.size(), "Should have exactly 3 validation constraint violations");
    }

}
