package com.example.StudentManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "students")
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter valid email")
    private String email;
    private String course;
    private int age;

    public Student()
    {  }

    public int getId()
    { return id; }

    public void setId(int id)
    { this.id = id; }

    public String getName()
    { return  name; }

    public void setName(String name)
    { this.name = name; }

    public String getEmail()
    { return email; }

    public void setEmail(String email)
    { this.email = email; }

    public String getCourse()
    { return course; }

    public void setCourse(String course)
    { this.course = course; }

    public int getAge()
    { return age; }

    public void setAge(int age)
    { this.age = age; }
}
