package com.example.scms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "roll number is required")
    @Column(nullable = false, unique = true, length = 20)
    private String rollNumber;

    @NotBlank(message = "name is required")
    @Column(nullable = false, length = 80)
    private String name;

    @Email(message = "enter a valid email")
    @Column(length = 120)
    private String email;

    @Column(name = "year_of_study")
    private int year;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    public Student() {}

    public Student(String rollNumber, String name, String email, int year, Course course) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.email = email;
        this.year = year;
        this.course = course;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
