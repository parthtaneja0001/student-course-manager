package com.example.scms.repository;

import com.example.scms.dto.StudentCourseDTO;
import com.example.scms.entity.Course;
import com.example.scms.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void existsByRollNumberWorks() {
        Course c = courseRepository.save(new Course("TST100", "Test Course", 3, "Test Dept"));
        studentRepository.save(new Student("R001", "Sample", "s@x.com", 1, c));

        assertTrue(studentRepository.existsByRollNumber("R001"));
        assertFalse(studentRepository.existsByRollNumber("R999"));
    }

    @Test
    void innerJoinQueryReturnsRows() {
        Course c1 = courseRepository.save(new Course("TST200", "Algo", 4, "CS"));
        Course c2 = courseRepository.save(new Course("TST201", "DB", 4, "CS"));
        studentRepository.save(new Student("J001", "A", "a@x.com", 2, c1));
        studentRepository.save(new Student("J002", "B", "b@x.com", 3, c2));

        List<StudentCourseDTO> rows = studentRepository.findStudentsWithCourse();

        assertEquals(2, rows.size());
        assertNotNull(rows.get(0).getCourseCode());
        assertNotNull(rows.get(0).getStudentName());
    }

    @Test
    void innerJoinSkipsStudentsWithoutCourse() {
        long before = studentRepository.findStudentsWithCourse().size();
        Student orphan = new Student("OR001", "Orphan", "o@x.com", 1, null);
        studentRepository.save(orphan);

        long after = studentRepository.findStudentsWithCourse().size();
        assertEquals(before, after);
    }
}
