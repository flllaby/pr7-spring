package com.example.pr7spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "teachings")
public class Teaching {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(value = 2000, message = "Год от 2000 до 2030")
    @Max(value = 2030, message = "Год от 2000 до 2030")
    @Column(name = "academic_year")
    private Integer academicYear;

    private Long teacherId;
    private Long groupId;
    private Long disciplineId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getAcademicYear() { return academicYear; }
    public void setAcademicYear(Integer academicYear) { this.academicYear = academicYear; }
    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
    public Long getGroupId() { return groupId; }
    public void setGroupId(Long groupId) { this.groupId = groupId; }
    public Long getDisciplineId() { return disciplineId; }
    public void setDisciplineId(Long disciplineId) { this.disciplineId = disciplineId; }
}