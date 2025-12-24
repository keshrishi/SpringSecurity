// File: src/main/java/com/rishi/SpringSecurity/StudentController.java
package com.rishi.SpringSecurity.controller;

import com.rishi.SpringSecurity.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    private List<Student> students = new ArrayList<>(List.of(
            new Student(1, "Rishi", 90),
            new Student(2, "Aman", 85),
            new Student(3, "John", 78)
    ));

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return students;
    }
    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping("/students")
    public String addStudent(@RequestBody Student newStudent) {
        students.add(newStudent);
        return "Student added successfully";
    }
}