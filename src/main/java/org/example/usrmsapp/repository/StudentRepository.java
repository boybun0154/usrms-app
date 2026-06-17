package org.example.usrmsapp.repository;

import org.example.usrmsapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.enrolledCourses ORDER BY s.lastName ASC")
    List<Student> findAllStudentsWithCoursesSortedByLastName();

    @Query("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.enrolledCourses WHERE s.studentId IN (" +
           "SELECT st.studentId FROM Student st JOIN st.enrolledCourses c WHERE c.creditScore >= 5) " +
           "ORDER BY s.lastName ASC")
    List<Student> findAllHonorRollStudents();
}
