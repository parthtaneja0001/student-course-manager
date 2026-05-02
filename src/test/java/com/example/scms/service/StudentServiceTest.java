package com.example.scms.service;

import com.example.scms.entity.Course;
import com.example.scms.entity.Student;
import com.example.scms.repository.CourseRepository;
import com.example.scms.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    private Course sampleCourse;

    @BeforeEach
    void setup() {
        sampleCourse = new Course("CS101", "Intro to Programming", 4, "Computer Science");
        sampleCourse.setId(1L);
    }

    @Test
    void getAllReturnsStudents() {
        Student s = new Student("21CS001", "Aarav", "a@b.com", 2, sampleCourse);
        when(studentRepository.findAll()).thenReturn(List.of(s));

        List<Student> result = studentService.getAll();

        assertEquals(1, result.size());
        assertEquals("Aarav", result.get(0).getName());
    }

    @Test
    void saveAttachesCourseAndPersists() {
        Student s = new Student("21CS099", "Test", "t@b.com", 1, null);
        when(studentRepository.existsByRollNumber("21CS099")).thenReturn(false);
        when(courseRepository.findById(1L)).thenReturn(Optional.of(sampleCourse));
        when(studentRepository.save(any(Student.class))).thenAnswer(inv -> inv.getArgument(0));

        Student saved = studentService.save(s, 1L);

        assertEquals(sampleCourse, saved.getCourse());
        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void saveRejectsDuplicateRollNumber() {
        Student s = new Student("21CS001", "Dup", "x@b.com", 2, null);
        when(studentRepository.existsByRollNumber("21CS001")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> studentService.save(s, 1L));
        verify(studentRepository, never()).save(any());
    }

    @Test
    void updateReplacesFields() {
        Student existing = new Student("21CS001", "Old", "old@b.com", 1, sampleCourse);
        existing.setId(10L);
        Student updated = new Student("21CS001", "New", "new@b.com", 3, null);

        when(studentRepository.findById(10L)).thenReturn(Optional.of(existing));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(sampleCourse));
        when(studentRepository.save(any(Student.class))).thenAnswer(inv -> inv.getArgument(0));

        Student result = studentService.update(10L, updated, 1L);

        assertEquals("New", result.getName());
        assertEquals(3, result.getYear());
    }

    @Test
    void updateThrowsWhenStudentMissing() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());
        Student dummy = new Student("21CS099", "x", "x@x.com", 1, null);

        assertThrows(IllegalArgumentException.class,
                () -> studentService.update(99L, dummy, 1L));
    }
}
