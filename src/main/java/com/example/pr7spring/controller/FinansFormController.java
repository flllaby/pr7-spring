package com.example.pr7spring.controller;

import com.example.pr7spring.model.Finans;
import com.example.pr7spring.repository.FinansRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/finances")
public class FinansFormController {

    @Autowired
    private FinansRepository finansRepository;

    @PostMapping("/add")
    public String addFinans(@RequestParam BigDecimal colVoDeneg) {
        Finans finans = new Finans();
        finans.setColVoDeneg(colVoDeneg);
        finansRepository.save(finans);
        return "redirect:/finances";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<Finans> finans = finansRepository.findById(id);
        model.addAttribute("finances", finans.isPresent() ? List.of(finans.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "financesList";
    }

    @GetMapping("/search/amount")
    public String searchByAmount(@RequestParam BigDecimal amount, Model model) {
        List<Finans> finances = finansRepository.findAll().stream()
                .filter(f -> f.getColVoDeneg() != null
                        && f.getColVoDeneg().compareTo(amount) == 0)
                .toList();
        model.addAttribute("finances", finances);
        model.addAttribute("searchParam", amount);
        return "financesList";
    }

    @PostMapping("/update")
    public String updateFinans(@RequestParam Long id, @RequestParam BigDecimal colVoDeneg) {
        Finans finans = finansRepository.findById(id).orElse(new Finans());
        finans.setColVoDeneg(colVoDeneg);
        finansRepository.save(finans);
        return "redirect:/finances";
    }

    @PostMapping("/delete")
    public String deleteFinans(@RequestParam Long id) {
        finansRepository.deleteById(id);
        return "redirect:/finances";
    }
}