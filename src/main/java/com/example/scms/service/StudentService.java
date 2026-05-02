package com.example.scms.service;

import com.example.scms.dto.StudentCourseDTO;
import com.example.scms.entity.Course;
import com.example.scms.entity.Student;
import com.example.scms.repository.CourseRepository;
import com.example.scms.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> getById(Long id) {
        return studentRepository.findById(id);
    }

    public Student save(Student student, Long courseId) {
        if (student.getId() == null && studentRepository.existsByRollNumber(student.getRollNumber())) {
            throw new IllegalArgumentException("roll number already exists: " + student.getRollNumber());
        }
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("invalid course id: " + courseId));
        student.setCourse(course);
        return studentRepository.save(student);
    }

    public Student update(Long id, Student updated, Long courseId) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("student not found with id " + id));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("invalid course id: " + courseId));

        if (!existing.getRollNumber().equals(updated.getRollNumber())
                && studentRepository.existsByRollNumber(updated.getRollNumber())) {
            throw new IllegalArgumentException("roll number already exists: " + updated.getRollNumber());
        }

        existing.setRollNumber(updated.getRollNumber());
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setYear(updated.getYear());
        existing.setCourse(course);
        return studentRepository.save(existing);
    }

    public List<StudentCourseDTO> getStudentsWithCourse() {
        return studentRepository.findStudentsWithCourse();
    }
}
