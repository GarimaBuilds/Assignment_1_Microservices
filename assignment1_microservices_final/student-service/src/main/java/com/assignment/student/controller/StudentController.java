package com.assignment.student.controller;

import com.assignment.student.dto.StudentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @GetMapping("/{studentId}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable String studentId) {
        if ("S101".equalsIgnoreCase(studentId)) {
            return ResponseEntity.ok(
                    new StudentResponse("S101", "Amit", "Java Full Stack")
            );
        }

        return ResponseEntity.notFound().build();
    }
}
