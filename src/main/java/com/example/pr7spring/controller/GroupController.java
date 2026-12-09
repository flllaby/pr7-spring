package com.example.pr7spring.controller;

import com.example.pr7spring.model.Group;
import com.example.pr7spring.repository.GroupRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@Tag(name = "Group API", description = "API для управления группами")
public class GroupController {

    @Autowired
    private GroupRepository groupRepository;

    @GetMapping
    @Operation(summary = "Получить все группы")
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить группу по ID")
    public ResponseEntity<Group> getGroupById(@PathVariable Long id) {
        return groupRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Создать группу")
    public ResponseEntity<Group> createGroup(@RequestBody Group group) {
        return ResponseEntity.status(HttpStatus.CREATED).body(groupRepository.save(group));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить группу")
    public ResponseEntity<Group> updateGroup(@PathVariable Long id, @RequestBody Group group) {
        if (!groupRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        group.setId(id);
        return ResponseEntity.ok(groupRepository.save(group));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить группу")
    public ResponseEntity<Void> deleteGroup(@PathVariable Long id) {
        if (!groupRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        groupRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}