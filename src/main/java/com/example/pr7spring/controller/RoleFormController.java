package com.example.pr7spring.controller;

import com.example.pr7spring.model.Role;
import com.example.pr7spring.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/roles")
public class RoleFormController {

    @Autowired
    private RoleRepository roleRepository;

    @PostMapping("/add")
    public String addRole(@RequestParam String name) {
        Role role = new Role();
        role.setName(name);
        roleRepository.save(role);
        return "redirect:/roles";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<Role> role = roleRepository.findById(id);
        model.addAttribute("roles", role.isPresent() ? List.of(role.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "rolesList";
    }

    @GetMapping("/search/name")
    public String searchByName(@RequestParam String name, Model model) {
        List<Role> roles = roleRepository.findAll().stream()
                .filter(r -> r.getName() != null
                        && r.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
        model.addAttribute("roles", roles);
        model.addAttribute("searchParam", name);
        return "rolesList";
    }

    @PostMapping("/update")
    public String updateRole(@RequestParam Long id, @RequestParam String name) {
        Role role = roleRepository.findById(id).orElse(new Role());
        role.setName(name);
        roleRepository.save(role);
        return "redirect:/roles";
    }

    @PostMapping("/delete")
    public String deleteRole(@RequestParam Long id) {
        roleRepository.deleteById(id);
        return "redirect:/roles";
    }
}