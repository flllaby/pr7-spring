package com.example.pr7spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "disciplines")
public class Discipline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название дисциплины не может быть пустым")
    @Size(min = 3, max = 150, message = "Название дисциплины от 3 до 150 символов")
    @Column(name = "discipline_name")
    private String disciplineName;

    @Min(value = 16, message = "Минимум 16 часов")
    @Max(value = 300, message = "Максимум 300 часов")
    private Integer hoursTotal;

    private String description;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDisciplineName() { return disciplineName; }
    public void setDisciplineName(String disciplineName) { this.disciplineName = disciplineName; }
    public Integer getHoursTotal() { return hoursTotal; }
    public void setHoursTotal(Integer hoursTotal) { this.hoursTotal = hoursTotal; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}