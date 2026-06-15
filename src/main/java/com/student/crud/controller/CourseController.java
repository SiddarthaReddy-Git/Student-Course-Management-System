package com.student.crud.controller;

import com.student.crud.entity.Course;
import com.student.crud.repository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseRepository courseRepo;

    public CourseController(CourseRepository courseRepo) {
        this.courseRepo = courseRepo;
    }

    @GetMapping("/add")
    public String addCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "addcourse"; // loads addcourse.html
    }

    @PostMapping("/add")
    public String saveCourse(@ModelAttribute Course course) {
        courseRepo.save(course);
        return "redirect:/courses";
    }

    @GetMapping
    public String listCourses(Model model) {
        model.addAttribute("courses", courseRepo.findAll());
        return "courses"; // loads courses.html
    }
}
