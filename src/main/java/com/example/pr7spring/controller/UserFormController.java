package com.example.pr7spring.controller;

import com.example.pr7spring.model.User;
import com.example.pr7spring.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UserFormController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/add")
    public String addUser(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String email,
                          @RequestParam(required = false) Long finansId) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setFinansId(finansId);
        userRepository.save(user);
        return "redirect:/users";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<User> user = userRepository.findById(id);
        model.addAttribute("users", user.isPresent() ? List.of(user.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "userList";
    }

    @GetMapping("/search/username")
    public String searchByUsername(@RequestParam String username, Model model) {
        List<User> users = userRepository.findAll().stream()
                .filter(u -> u.getUsername() != null
                        && u.getUsername().toLowerCase().contains(username.toLowerCase()))
                .toList();
        model.addAttribute("users", users);
        model.addAttribute("searchParam", username);
        return "userList";
    }

    @PostMapping("/update")
    public String updateUser(@RequestParam Long id,
                             @RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String email,
                             @RequestParam(required = false) Long finansId) {
        User user = userRepository.findById(id).orElse(new User());
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setFinansId(finansId);
        userRepository.save(user);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userRepository.deleteById(id);
        return "redirect:/users";
    }
}