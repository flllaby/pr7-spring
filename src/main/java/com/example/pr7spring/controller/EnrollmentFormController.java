package com.example.pr7spring.controller;

import com.example.pr7spring.model.Enrollment;
import com.example.pr7spring.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentFormController {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @PostMapping("/add")
    public String addEnrollment(@RequestParam(required = false) Integer grade,
                                @RequestParam(required = false) String examDate,
                                @RequestParam(required = false) Integer semester,
                                @RequestParam(required = false) Long studentId,
                                @RequestParam(required = false) Long disciplineId) {
        Enrollment enrollment = new Enrollment();
        enrollment.setGrade(grade);
        if (examDate != null && !examDate.isEmpty()) {
            enrollment.setExamDate(LocalDate.parse(examDate));
        }
        enrollment.setSemester(semester);
        enrollment.setStudentId(studentId);
        enrollment.setDisciplineId(disciplineId);
        enrollmentRepository.save(enrollment);
        return "redirect:/enrollments";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
        model.addAttribute("enrollments", enrollment.isPresent() ? List.of(enrollment.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "enrollmentList";
    }

    @PostMapping("/update")
    public String updateEnrollment(@RequestParam Long id,
                                   @RequestParam(required = false) Integer grade,
                                   @RequestParam(required = false) String examDate,
                                   @RequestParam(required = false) Integer semester,
                                   @RequestParam(required = false) Long studentId,
                                   @RequestParam(required = false) Long disciplineId) {
        Enrollment enrollment = enrollmentRepository.findById(id).orElse(new Enrollment());
        enrollment.setGrade(grade);
        if (examDate != null && !examDate.isEmpty()) {
            enrollment.setExamDate(LocalDate.parse(examDate));
        }
        enrollment.setSemester(semester);
        enrollment.setStudentId(studentId);
        enrollment.setDisciplineId(disciplineId);
        enrollmentRepository.save(enrollment);
        return "redirect:/enrollments";
    }

    @PostMapping("/delete")
    public String deleteEnrollment(@RequestParam Long id) {
        enrollmentRepository.deleteById(id);
        return "redirect:/enrollments";
    }
}