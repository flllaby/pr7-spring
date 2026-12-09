package com.example.pr7spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "groups")
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название группы не может быть пустым")
    @Size(min = 2, max = 20, message = "Название группы от 2 до 20 символов")
    @Column(name = "group_name")
    private String groupName;

    @Min(value = 1, message = "Курс от 1 до 4")
    @Max(value = 4, message = "Курс от 1 до 4")
    private Integer course;

    private Integer yearOfStudy;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public Integer getCourse() { return course; }
    public void setCourse(Integer course) { this.course = course; }
    public Integer getYearOfStudy() { return yearOfStudy; }
    public void setYearOfStudy(Integer yearOfStudy) { this.yearOfStudy = yearOfStudy; }
}