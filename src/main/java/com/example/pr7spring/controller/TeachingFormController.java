package com.example.pr7spring.controller;

import com.example.pr7spring.model.Teaching;
import com.example.pr7spring.repository.TeachingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/teachings")
public class TeachingFormController {

    @Autowired
    private TeachingRepository teachingRepository;

    @PostMapping("/add")
    public String addTeaching(@RequestParam(required = false) Integer academicYear,
                              @RequestParam(required = false) Long teacherId,
                              @RequestParam(required = false) Long groupId,
                              @RequestParam(required = false) Long disciplineId) {
        Teaching teaching = new Teaching();
        teaching.setAcademicYear(academicYear);
        teaching.setTeacherId(teacherId);
        teaching.setGroupId(groupId);
        teaching.setDisciplineId(disciplineId);
        teachingRepository.save(teaching);
        return "redirect:/teachings";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<Teaching> teaching = teachingRepository.findById(id);
        model.addAttribute("teachings", teaching.isPresent() ? List.of(teaching.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "teachingList";
    }

    @PostMapping("/update")
    public String updateTeaching(@RequestParam Long id,
                                 @RequestParam(required = false) Integer academicYear,
                                 @RequestParam(required = false) Long teacherId,
                                 @RequestParam(required = false) Long groupId,
                                 @RequestParam(required = false) Long disciplineId) {
        Teaching teaching = teachingRepository.findById(id).orElse(new Teaching());
        teaching.setAcademicYear(academicYear);
        teaching.setTeacherId(teacherId);
        teaching.setGroupId(groupId);
        teaching.setDisciplineId(disciplineId);
        teachingRepository.save(teaching);
        return "redirect:/teachings";
    }

    @PostMapping("/delete")
    public String deleteTeaching(@RequestParam Long id) {
        teachingRepository.deleteById(id);
        return "redirect:/teachings";
    }
}