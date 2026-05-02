package com.example.scms.service;

import com.example.scms.entity.Course;
import com.example.scms.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    public Optional<Course> getById(Long id) {
        return courseRepository.findById(id);
    }

    public Course save(Course course) {
        if (course.getId() == null && courseRepository.existsByCode(course.getCode())) {
            throw new IllegalArgumentException("course code already exists: " + course.getCode());
        }
        return courseRepository.save(course);
    }

    public Course update(Long id, Course updated) {
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("course not found with id " + id));

        if (!existing.getCode().equals(updated.getCode())
                && courseRepository.existsByCode(updated.getCode())) {
            throw new IllegalArgumentException("course code already exists: " + updated.getCode());
        }

        existing.setCode(updated.getCode());
        existing.setName(updated.getName());
        existing.setCredits(updated.getCredits());
        existing.setDepartment(updated.getDepartment());
        return courseRepository.save(existing);
    }
}
