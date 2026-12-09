package com.example.pr7spring.controller;

import com.example.pr7spring.model.Dataset;
import com.example.pr7spring.repository.DatasetRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datasets")
@Tag(name = "Dataset API", description = "API для управления личными данными")
public class DatasetController {

    @Autowired
    private DatasetRepository datasetRepository;

    @GetMapping
    @Operation(summary = "Получить все личные данные")
    public List<Dataset> getAllDatasets() {
        return datasetRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить личные данные по ID")
    public ResponseEntity<Dataset> getDatasetById(@PathVariable Long id) {
        return datasetRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Создать личные данные")
    public ResponseEntity<Dataset> createDataset(@RequestBody Dataset dataset) {
        return ResponseEntity.status(HttpStatus.CREATED).body(datasetRepository.save(dataset));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить личные данные")
    public ResponseEntity<Dataset> updateDataset(@PathVariable Long id, @RequestBody Dataset dataset) {
        if (!datasetRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        dataset.setId(id);
        return ResponseEntity.ok(datasetRepository.save(dataset));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить личные данные")
    public ResponseEntity<Void> deleteDataset(@PathVariable Long id) {
        if (!datasetRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        datasetRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}