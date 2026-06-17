package org.example.usrmsapp.dto;

import lombok.Builder;

@Builder
public record CourseResponse(
    Long courseId,
    String courseCode,
    String courseName,
    Integer creditScore
) {}
