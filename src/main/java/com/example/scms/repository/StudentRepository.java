package com.example.scms.repository;

import com.example.scms.dto.StudentCourseDTO;
import com.example.scms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByRollNumber(String rollNumber);

    @Query("SELECT new com.example.scms.dto.StudentCourseDTO(" +
           "s.id, s.rollNumber, s.name, s.email, s.year, c.code, c.name, c.department) " +
           "FROM Student s INNER JOIN s.course c ORDER BY c.code, s.rollNumber")
    List<StudentCourseDTO> findStudentsWithCourse();
}
