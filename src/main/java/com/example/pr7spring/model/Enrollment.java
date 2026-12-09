package com.example.pr7spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "enrollments")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(value = 2, message = "Оценка от 2 до 5")
    @Max(value = 5, message = "Оценка от 2 до 5")
    private Integer grade;

    private LocalDate examDate;

    @Min(value = 1, message = "Семестр от 1 до 8")
    @Max(value = 8, message = "Семестр от 1 до 8")
    private Integer semester;

    private Long studentId;
    private Long disciplineId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getGrade() { return grade; }
    public void setGrade(Integer grade) { this.grade = grade; }
    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getDisciplineId() { return disciplineId; }
    public void setDisciplineId(Long disciplineId) { this.disciplineId = disciplineId; }
}