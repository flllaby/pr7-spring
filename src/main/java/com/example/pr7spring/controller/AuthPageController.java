package com.example.pr7spring.controller;

import com.example.pr7spring.model.Role;
import com.example.pr7spring.model.User;
import com.example.pr7spring.repository.RoleRepository;
import com.example.pr7spring.repository.UserRepository;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Hidden
@Controller
public class AuthPageController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String password,
                               @RequestParam String email,
                               Model model) {
        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "Пользователь с таким логином уже существует");
            return "register";
        }
        if (userRepository.existsByEmail(email)) {
            model.addAttribute("error", "Пользователь с таким email уже существует");
            return "register";
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setActive(true);

        Optional<Role> userRole = roleRepository.findByName("USER");
        userRole.ifPresent(user::setRole);

        userRepository.save(user);

        return "redirect:/login";
    }
}