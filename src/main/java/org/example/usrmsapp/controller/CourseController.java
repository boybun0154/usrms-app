package org.example.usrmsapp.controller;

import lombok.RequiredArgsConstructor;
import org.example.usrmsapp.service.CourseService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
}
