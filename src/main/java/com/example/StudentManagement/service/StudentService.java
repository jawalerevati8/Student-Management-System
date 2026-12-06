package com.example.StudentManagement.service;

import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService
{
    private final StudentRepository repository;

    public StudentService(StudentRepository repository)
    { this.repository = repository; }

    //Add Student
    public Student addStudent(Student student)
    { return  repository.save(student); }

    //Get All Students
    public List<Student> getAllStudents()
    { return repository.findAll(); }

    //Get Student By ID
    public Student getStudntByID(int id)
    { return repository.findById(id).orElse(null); }

    //Update Student
    public Student updateStudent(int id, Student student)
    {
        Student oldStudent = getStudntByID(id);

        if (oldStudent == null) {
            return null;
        }

        oldStudent.setName(student.getName());

        oldStudent.setEmail(student.getEmail());

        oldStudent.setCourse(student.getCourse());

        oldStudent.setAge(student.getAge());

        return repository.save(oldStudent);
    }

    //Delete Student
    public void deleteStudent(int id)
    {
        repository.deleteById(id);
    }
}