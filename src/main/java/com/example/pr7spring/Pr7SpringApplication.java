package com.example.pr7spring;

import com.example.pr7spring.model.Role;
import com.example.pr7spring.model.User;
import com.example.pr7spring.repository.RoleRepository;
import com.example.pr7spring.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Pr7SpringApplication implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(Pr7SpringApplication.class, args);
    }

    @Override
    public void run(String... args) {
        if (roleRepository.findByName("ADMIN").isEmpty()) {
            Role adminRole = new Role();
            adminRole.setName("ADMIN");
            roleRepository.save(adminRole);
        }
        if (roleRepository.findByName("USER").isEmpty()) {
            Role userRole = new Role();
            userRole.setName("USER");
            roleRepository.save(userRole);
        }
        if (roleRepository.findByName("TEACHER").isEmpty()) {
            Role teacherRole = new Role();
            teacherRole.setName("TEACHER");
            roleRepository.save(teacherRole);
        }

        User admin = userRepository.findByUsername("admin").orElse(new User());
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("2547"));
        admin.setEmail("admin@mpt.ru");
        admin.setActive(true);
        admin.setRole(roleRepository.findByName("ADMIN").orElse(null));
        userRepository.save(admin);

        System.out.println("админчик готов: логин=admin, пароль=2547");
    }
}