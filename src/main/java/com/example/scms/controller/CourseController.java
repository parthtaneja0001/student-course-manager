package com.example.scms.controller;

import com.example.scms.entity.Course;
import com.example.scms.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.getAll());
        return "courses";
    }

    @GetMapping("/new")
    public String addForm(Model model) {
        model.addAttribute("course", new Course());
        return "add-course";
    }

    @PostMapping("/save")
    public String saveCourse(@Valid @ModelAttribute("course") Course course,
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-course";
        }
        try {
            courseService.save(course);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "add-course";
        }
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Course course = courseService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("course not found"));
        model.addAttribute("course", course);
        return "edit-course";
    }

    @PostMapping("/update/{id}")
    public String updateCourse(@PathVariable Long id,
                               @Valid @ModelAttribute("course") Course course,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "edit-course";
        }
        try {
            courseService.update(id, course);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "edit-course";
        }
        return "redirect:/courses";
    }
}
