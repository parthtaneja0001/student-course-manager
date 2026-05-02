package com.example.scms.dto;

public class StudentCourseDTO {

    private Long studentId;
    private String rollNumber;
    private String studentName;
    private String email;
    private Integer year;
    private String courseCode;
    private String courseName;
    private String department;

    public StudentCourseDTO(Long studentId, String rollNumber, String studentName, String email,
                            Integer year, String courseCode, String courseName, String department) {
        this.studentId = studentId;
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.email = email;
        this.year = year;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.department = department;
    }

    public Long getStudentId() { return studentId; }
    public String getRollNumber() { return rollNumber; }
    public String getStudentName() { return studentName; }
    public String getEmail() { return email; }
    public Integer getYear() { return year; }
    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public String getDepartment() { return department; }
}
