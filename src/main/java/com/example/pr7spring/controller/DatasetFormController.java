package com.example.pr7spring.controller;

import com.example.pr7spring.model.Dataset;
import com.example.pr7spring.repository.DatasetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/datasets")
public class DatasetFormController {

    @Autowired
    private DatasetRepository datasetRepository;

    @PostMapping("/add")
    public String addDataset(@RequestParam(required = false) String snils,
                             @RequestParam(required = false) String phone,
                             @RequestParam(required = false) String pussport,
                             @RequestParam(required = false) Integer course,
                             @RequestParam(required = false) Long userId) {
        Dataset dataset = new Dataset();
        dataset.setSnils(snils);
        dataset.setPhone(phone);
        dataset.setPussport(pussport);
        dataset.setCourse(course);
        dataset.setUserId(userId);
        datasetRepository.save(dataset);
        return "redirect:/datasets";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<Dataset> dataset = datasetRepository.findById(id);
        model.addAttribute("datasets", dataset.isPresent() ? List.of(dataset.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "datasetList";
    }

    @GetMapping("/search/user")
    public String searchByUser(@RequestParam Long userId, Model model) {
        List<Dataset> datasets = datasetRepository.findAll().stream()
                .filter(d -> d.getUserId() != null && d.getUserId().equals(userId))
                .toList();
        model.addAttribute("datasets", datasets);
        model.addAttribute("searchParam", userId);
        return "datasetList";
    }

    @GetMapping("/search/snils")
    public String searchBySnils(@RequestParam String snils, Model model) {
        List<Dataset> datasets = datasetRepository.findAll().stream()
                .filter(d -> d.getSnils() != null && d.getSnils().equals(snils))
                .toList();
        model.addAttribute("datasets", datasets);
        model.addAttribute("searchParam", snils);
        return "datasetList";
    }

    @PostMapping("/update")
    public String updateDataset(@RequestParam Long id,
                                @RequestParam(required = false) String snils,
                                @RequestParam(required = false) String phone,
                                @RequestParam(required = false) String pussport,
                                @RequestParam(required = false) Integer course,
                                @RequestParam(required = false) Long userId) {
        Dataset dataset = datasetRepository.findById(id).orElse(new Dataset());
        dataset.setSnils(snils);
        dataset.setPhone(phone);
        dataset.setPussport(pussport);
        dataset.setCourse(course);
        dataset.setUserId(userId);
        datasetRepository.save(dataset);
        return "redirect:/datasets";
    }

    @PostMapping("/delete")
    public String deleteDataset(@RequestParam Long id) {
        datasetRepository.deleteById(id);
        return "redirect:/datasets";
    }
}