package org.example.usrmsapp.dto;

import lombok.Builder;
import java.time.LocalDate;
import java.util.Set;

@Builder
public record StudentResponse(
    Long studentId,
    String matricNumber,
    String firstName,
    String lastName,
    LocalDate dateOfAdmission,
    Set<CourseResponse> enrolledCourses,
    Integer totalCreditScore
) {}
