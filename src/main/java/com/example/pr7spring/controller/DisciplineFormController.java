package com.example.pr7spring.controller;

import com.example.pr7spring.model.Discipline;
import com.example.pr7spring.repository.DisciplineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/disciplines")
public class DisciplineFormController {

    @Autowired
    private DisciplineRepository disciplineRepository;

    @PostMapping("/add")
    public String addDiscipline(@RequestParam String disciplineName,
                                @RequestParam(required = false) Integer hoursTotal,
                                @RequestParam(required = false) String description) {
        Discipline discipline = new Discipline();
        discipline.setDisciplineName(disciplineName);
        discipline.setHoursTotal(hoursTotal);
        discipline.setDescription(description);
        disciplineRepository.save(discipline);
        return "redirect:/disciplines";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<Discipline> discipline = disciplineRepository.findById(id);
        model.addAttribute("disciplines", discipline.isPresent() ? List.of(discipline.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "disciplineList";
    }

    @GetMapping("/search/name")
    public String searchByName(@RequestParam String disciplineName, Model model) {
        List<Discipline> disciplines = disciplineRepository.findAll().stream()
                .filter(d -> d.getDisciplineName() != null
                        && d.getDisciplineName().toLowerCase().contains(disciplineName.toLowerCase()))
                .toList();
        model.addAttribute("disciplines", disciplines);
        model.addAttribute("searchParam", disciplineName);
        return "disciplineList";
    }

    @PostMapping("/update")
    public String updateDiscipline(@RequestParam Long id,
                                   @RequestParam String disciplineName,
                                   @RequestParam(required = false) Integer hoursTotal,
                                   @RequestParam(required = false) String description) {
        Discipline discipline = disciplineRepository.findById(id).orElse(new Discipline());
        discipline.setDisciplineName(disciplineName);
        discipline.setHoursTotal(hoursTotal);
        discipline.setDescription(description);
        disciplineRepository.save(discipline);
        return "redirect:/disciplines";
    }

    @PostMapping("/delete")
    public String deleteDiscipline(@RequestParam Long id) {
        disciplineRepository.deleteById(id);
        return "redirect:/disciplines";
    }
}