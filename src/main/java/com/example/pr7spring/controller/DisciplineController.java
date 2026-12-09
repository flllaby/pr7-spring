package com.example.pr7spring.controller;

import com.example.pr7spring.model.Discipline;
import com.example.pr7spring.repository.DisciplineRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
@Tag(name = "Discipline API", description = "API для управления дисциплинами")
public class DisciplineController {

    @Autowired
    private DisciplineRepository disciplineRepository;

    @GetMapping
    @Operation(summary = "Получить все дисциплины")
    public List<Discipline> getAllDisciplines() {
        return disciplineRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить дисциплину по ID")
    public ResponseEntity<Discipline> getDisciplineById(@PathVariable Long id) {
        return disciplineRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Создать дисциплину")
    public ResponseEntity<Discipline> createDiscipline(@RequestBody Discipline discipline) {
        return ResponseEntity.status(HttpStatus.CREATED).body(disciplineRepository.save(discipline));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить дисциплину")
    public ResponseEntity<Discipline> updateDiscipline(@PathVariable Long id, @RequestBody Discipline discipline) {
        if (!disciplineRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        discipline.setId(id);
        return ResponseEntity.ok(disciplineRepository.save(discipline));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить дисциплину")
    public ResponseEntity<Void> deleteDiscipline(@PathVariable Long id) {
        if (!disciplineRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        disciplineRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}