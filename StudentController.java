package com.student.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.student.app.model.Student;
import com.student.app.service.StudentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/students")
public class StudentController {
   
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    /**
     * List all students.
     * Note: 'msg' is now handled automatically by Flash Attributes 
     * if it exists in the model.
     */
    @GetMapping
    public String list(Model model) {
         model.addAttribute("students", service.findAll());
        return "students/list";
    }

    /**
     * Show the Add Student form.
     */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/add";
    }

    /**
     * Handle Add Student (POST).
     * RedirectAttributes allows us to send a success message to the list page.
     */
    @PostMapping
    public String addStudent(@Valid @ModelAttribute("student") Student student,
                             BindingResult result,
                             RedirectAttributes ra) {
        
        // Custom validation: check for duplicate email
        if (student.getEmail() != null && service.emailExists(student.getEmail())) {
            result.rejectValue("email", "duplicate", "Email already exists");
        }

        if (result.hasErrors()) {
            return "students/add";
        }

        service.save(student);
        ra.addFlashAttribute("msg", "Student added successfully!");
        return "redirect:/students";
    }

    /**
     * Delete student.
     * Mapping matches the HTML: th:action="@{/students/delete/{id}(id=${s.id})}"
     */
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes ra) {
        service.deleteById(id);
        ra.addFlashAttribute("msg", "Student deleted successfully!");
        return "redirect:/students";
    }
}