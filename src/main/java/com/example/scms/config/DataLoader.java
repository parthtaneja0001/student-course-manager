package com.example.scms.config;

import com.example.scms.entity.Course;
import com.example.scms.entity.Student;
import com.example.scms.repository.CourseRepository;
import com.example.scms.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner seed(CourseRepository courseRepo, StudentRepository studentRepo) {
        return args -> {
            if (courseRepo.count() > 0) return;

            List<Course> courses = List.of(
                    new Course("CS101", "Intro to Programming", 4, "Computer Science"),
                    new Course("CS204", "Data Structures", 4, "Computer Science"),
                    new Course("MA210", "Linear Algebra", 3, "Mathematics"),
                    new Course("PH150", "Mechanics", 3, "Physics"),
                    new Course("EE220", "Digital Logic", 4, "Electronics"),
                    new Course("CS305", "Database Systems", 4, "Computer Science"),
                    new Course("HU110", "Technical English", 2, "Humanities"),
                    new Course("CS340", "Operating Systems", 4, "Computer Science"),
                    new Course("MA220", "Discrete Math", 3, "Mathematics"),
                    new Course("CS410", "Machine Learning", 4, "Computer Science")
            );
            courseRepo.saveAll(courses);

            List<Student> students = List.of(
                    new Student("21CS001", "Aarav Sharma",   "aarav.s@example.com",   2, courses.get(0)),
                    new Student("21CS002", "Diya Patel",     "diya.p@example.com",    2, courses.get(1)),
                    new Student("21MA003", "Ishaan Verma",   "ishaan.v@example.com",  3, courses.get(2)),
                    new Student("21PH004", "Meera Iyer",     "meera.i@example.com",   1, courses.get(3)),
                    new Student("21EE005", "Rohan Gupta",    "rohan.g@example.com",   3, courses.get(4)),
                    new Student("21CS006", "Saanvi Reddy",   "saanvi.r@example.com",  4, courses.get(5)),
                    new Student("21HU007", "Vihaan Khan",    "vihaan.k@example.com",  1, courses.get(6)),
                    new Student("21CS008", "Anaya Joshi",    "anaya.j@example.com",   3, courses.get(7)),
                    new Student("21MA009", "Kabir Nair",     "kabir.n@example.com",   2, courses.get(8)),
                    new Student("21CS010", "Tara Menon",     "tara.m@example.com",    4, courses.get(9))
            );
            studentRepo.saveAll(students);
        };
    }
}
