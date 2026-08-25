package com.assignment.course.controller;

import com.assignment.course.dto.CourseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @GetMapping("/{courseId}")
    public ResponseEntity<CourseResponse> getCourse(@PathVariable String courseId) {
        if ("C101".equalsIgnoreCase(courseId)) {
            return ResponseEntity.ok(
                    new CourseResponse("C101", "Java Full Stack", "6 Months")
            );
        }

        return ResponseEntity.notFound().build();
    }
}
