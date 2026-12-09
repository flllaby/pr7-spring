package com.example.pr7spring.controller;

import com.example.pr7spring.model.Teaching;
import com.example.pr7spring.repository.TeachingRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachings")
@Tag(name = "Teaching API", description = "API для управления преподаванием")
public class TeachingController {

    @Autowired
    private TeachingRepository teachingRepository;

    @GetMapping
    @Operation(summary = "Получить все записи о преподавании")
    public List<Teaching> getAllTeachings() {
        return teachingRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить запись по ID")
    public ResponseEntity<Teaching> getTeachingById(@PathVariable Long id) {
        return teachingRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Создать запись о преподавании")
    public ResponseEntity<Teaching> createTeaching(@RequestBody Teaching teaching) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teachingRepository.save(teaching));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить запись о преподавании")
    public ResponseEntity<Teaching> updateTeaching(@PathVariable Long id, @RequestBody Teaching teaching) {
        if (!teachingRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        teaching.setId(id);
        return ResponseEntity.ok(teachingRepository.save(teaching));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить запись о преподавании")
    public ResponseEntity<Void> deleteTeaching(@PathVariable Long id) {
        if (!teachingRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        teachingRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}