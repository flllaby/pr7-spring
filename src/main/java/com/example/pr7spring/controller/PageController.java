package com.example.pr7spring.controller;

import com.example.pr7spring.repository.*;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Hidden
@Controller
public class PageController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private DisciplineRepository disciplineRepository;

    @Autowired
    private FinansRepository finansRepository;

    @Autowired
    private TeachingRepository teachingRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private DatasetRepository datasetRepository;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping({"/", "/index"})
    public String index() {
        return "index";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "error/accessDenied";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "userList";
    }

    @GetMapping("/groups")
    public String groups(Model model) {
        model.addAttribute("groups", groupRepository.findAll());
        return "groupList";
    }

    @GetMapping("/disciplines")
    public String disciplines(Model model) {
        model.addAttribute("disciplines", disciplineRepository.findAll());
        return "disciplineList";
    }

    @GetMapping("/finances")
    public String finances(Model model) {
        model.addAttribute("finances", finansRepository.findAll());
        return "financesList";
    }

    @GetMapping("/teachings")
    public String teachings(Model model) {
        model.addAttribute("teachings", teachingRepository.findAll());
        return "teachingList";
    }

    @GetMapping("/enrollments")
    public String enrollments(Model model) {
        model.addAttribute("enrollments", enrollmentRepository.findAll());
        return "enrollmentList";
    }

    @GetMapping("/datasets")
    public String datasets(Model model) {
        model.addAttribute("datasets", datasetRepository.findAll());
        return "datasetList";
    }

    @GetMapping("/roles")
    public String roles(Model model) {
        model.addAttribute("roles", roleRepository.findAll());
        return "rolesList";
    }
}