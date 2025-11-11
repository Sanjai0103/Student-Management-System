package com.example.student_crud.controller;

import com.example.student_crud.entity.Student;
import com.example.student_crud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("listStudents", repo.findAll());
        return "index"; // ➜ it should load index.html from templates
    }

    @GetMapping("/new")
    public String showForm(Student student) {
        return "new";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {
        repo.save(student);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Student student = repo.findById(id).orElseThrow();
        model.addAttribute("student", student);
        return "edit";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
