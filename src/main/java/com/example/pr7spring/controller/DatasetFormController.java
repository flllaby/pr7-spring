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
                             @RequestParam(required = false) String userId) {

        Dataset dataset = new Dataset();
        dataset.setSnils(snils);
        dataset.setPhone(phone);
        dataset.setPussport(pussport);
        dataset.setCourse(course);

        // Безопасное преобразование userId
        if (userId != null && !userId.trim().isEmpty()) {
            try {
                dataset.setUserId(Long.parseLong(userId.trim()));
            } catch (NumberFormatException e) {
                dataset.setUserId(null);
            }
        } else {
            dataset.setUserId(null);
        }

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
    public String updateDataset(@RequestParam(required = false) String id, // String вместо Long
                                @RequestParam(required = false) String snils,
                                @RequestParam(required = false) String phone,
                                @RequestParam(required = false) String pussport,
                                @RequestParam(required = false) Integer course,
                                @RequestParam(required = false) String userId) { // String вместо Long

        // Безопасное преобразование id
        if (id == null || id.trim().isEmpty()) {
            return "redirect:/datasets"; // если id нет, просто возвращаемся
        }

        long parsedId;
        try {
            parsedId = Long.parseLong(id.trim());
        } catch (NumberFormatException e) {
            return "redirect:/datasets";
        }

        Dataset dataset = datasetRepository.findById(parsedId).orElse(new Dataset());
        dataset.setSnils(snils);
        dataset.setPhone(phone);
        dataset.setPussport(pussport);
        dataset.setCourse(course);

        // Безопасное преобразование userId
        if (userId != null && !userId.trim().isEmpty()) {
            try {
                dataset.setUserId(Long.parseLong(userId.trim()));
            } catch (NumberFormatException e) {
                dataset.setUserId(null);
            }
        } else {
            dataset.setUserId(null);
        }

        datasetRepository.save(dataset);
        return "redirect:/datasets";
    }

    @PostMapping("/delete")
    public String deleteDataset(@RequestParam Long id) {
        datasetRepository.deleteById(id);
        return "redirect:/datasets";
    }
}