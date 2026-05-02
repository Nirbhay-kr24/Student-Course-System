package com.nirbhay.studentcourse.controller;

import com.nirbhay.studentcourse.entity.Student;
import com.nirbhay.studentcourse.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;


    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "list";
    }


    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        return "add";
    }


    @PostMapping("/save")
    public String save(@ModelAttribute Student student) {
        try {
            service.save(student);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return "error";
        }
        return "redirect:/";
    }


    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "update";
    }


    @PostMapping("/update")
    public String update(@ModelAttribute Student student) {
        try {
            service.update(student.getId(), student);
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
        return "redirect:/";
    }

    @GetMapping("/students-with-courses")
    public String studentsWithCourses(Model model) {
        model.addAttribute("students", service.getStudentsWithCourses());
        return "list";
    }
}