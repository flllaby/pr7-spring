package com.example.pr7spring.controller;

import com.example.pr7spring.model.Finans;
import com.example.pr7spring.repository.FinansRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/finances")
@Tag(name = "Finans API", description = "API для управления финансами")
public class FinansController {

    @Autowired
    private FinansRepository finansRepository;

    @GetMapping
    @Operation(summary = "Получить все финансы")
    public List<Finans> getAllFinances() {
        return finansRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить финансы по ID")
    public ResponseEntity<Finans> getFinansById(@PathVariable Long id) {
        return finansRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Создать финансовую запись")
    public ResponseEntity<Finans> createFinans(@RequestBody Finans finans) {
        return ResponseEntity.status(HttpStatus.CREATED).body(finansRepository.save(finans));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить финансовую запись")
    public ResponseEntity<Finans> updateFinans(@PathVariable Long id, @RequestBody Finans finans) {
        if (!finansRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        finans.setIdFinans(id);
        return ResponseEntity.ok(finansRepository.save(finans));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить финансовую запись")
    public ResponseEntity<Void> deleteFinans(@PathVariable Long id) {
        if (!finansRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        finansRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}