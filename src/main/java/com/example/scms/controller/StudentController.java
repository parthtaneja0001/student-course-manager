package com.example.scms.controller;

import com.example.scms.entity.Student;
import com.example.scms.service.CourseService;
import com.example.scms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAll());
        return "students";
    }

    @GetMapping("/joined")
    public String joinedView(Model model) {
        model.addAttribute("rows", studentService.getStudentsWithCourse());
        return "join-view";
    }

    @GetMapping("/new")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseService.getAll());
        return "add-student";
    }

    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student,
                              BindingResult result,
                              @RequestParam("courseId") Long courseId,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.getAll());
            return "add-student";
        }
        try {
            studentService.save(student, courseId);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("courses", courseService.getAll());
            return "add-student";
        }
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Student student = studentService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("student not found"));
        model.addAttribute("student", student);
        model.addAttribute("courses", courseService.getAll());
        return "edit-student";
    }

    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @Valid @ModelAttribute("student") Student student,
                                BindingResult result,
                                @RequestParam("courseId") Long courseId,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.getAll());
            return "edit-student";
        }
        try {
            studentService.update(id, student, courseId);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("courses", courseService.getAll());
            return "edit-student";
        }
        return "redirect:/students";
    }
}
