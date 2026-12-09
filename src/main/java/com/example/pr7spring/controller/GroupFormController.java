package com.example.pr7spring.controller;

import com.example.pr7spring.model.Group;
import com.example.pr7spring.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/groups")
public class GroupFormController {

    @Autowired
    private GroupRepository groupRepository;

    @PostMapping("/add")
    public String addGroup(@RequestParam String groupName,
                           @RequestParam(required = false) Integer course,
                           @RequestParam(required = false) Integer yearOfStudy) {
        Group group = new Group();
        group.setGroupName(groupName);
        group.setCourse(course);
        group.setYearOfStudy(yearOfStudy);
        groupRepository.save(group);
        return "redirect:/groups";
    }

    @GetMapping("/search/id")
    public String searchById(@RequestParam Long id, Model model) {
        Optional<Group> group = groupRepository.findById(id);
        model.addAttribute("groups", group.isPresent() ? List.of(group.get()) : List.of());
        model.addAttribute("searchParam", id);
        return "groupList";
    }

    @GetMapping("/search/name")
    public String searchByName(@RequestParam String groupName, Model model) {
        List<Group> groups = groupRepository.findAll().stream()
                .filter(g -> g.getGroupName() != null
                        && g.getGroupName().toLowerCase().contains(groupName.toLowerCase()))
                .toList();
        model.addAttribute("groups", groups);
        model.addAttribute("searchParam", groupName);
        return "groupList";
    }

    @PostMapping("/update")
    public String updateGroup(@RequestParam Long id,
                              @RequestParam String groupName,
                              @RequestParam(required = false) Integer course,
                              @RequestParam(required = false) Integer yearOfStudy) {
        Group group = groupRepository.findById(id).orElse(new Group());
        group.setGroupName(groupName);
        group.setCourse(course);
        group.setYearOfStudy(yearOfStudy);
        groupRepository.save(group);
        return "redirect:/groups";
    }

    @PostMapping("/delete")
    public String deleteGroup(@RequestParam Long id) {
        groupRepository.deleteById(id);
        return "redirect:/groups";
    }
}