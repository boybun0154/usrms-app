package org.example.usrmsapp.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.usrmsapp.repository.CourseRepository;
import org.example.usrmsapp.service.CourseService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
}
