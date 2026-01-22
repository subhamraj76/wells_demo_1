package com.example.demo.controller;

import com.example.demo.entity.student;
import com.example.demo.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // POST API
    @PostMapping
    public student addStudent(@RequestBody student student) {
        return repository.save(student);
    }

    // GET API
    @GetMapping
    public List<student> getAllStudents() {
        return repository.findAll();
    }
}
