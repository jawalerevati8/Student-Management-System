package com.example.StudentManagement.controller;

import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController
{
    private final StudentService service;

    public StudentController(StudentService service)
    { this.service = service; }

    @PostMapping
    public Student addStudent(@Valid @RequestBody Student student)
    { return service.addStudent(student); }

    @GetMapping
    public List<Student> getAllStudent()
    { return service.getAllStudents(); }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id)
    { return service.getStudntByID(id); }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @Valid @RequestBody Student student)
    { return  service.updateStudent(id, student); }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id)
    { service.deleteStudent(id);
      return "Student deleted successfully";
    }
}