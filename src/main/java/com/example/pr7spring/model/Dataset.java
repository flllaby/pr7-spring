package com.example.pr7spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "datasets")
public class Dataset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(regexp = "^\\d{3}-\\d{3}-\\d{3}$", message = "СНИЛС должен быть формата XXX-XXX-XXX")
    private String snils;

    @Pattern(regexp = "^\\+?\\d{10,15}$", message = "Телефон должен содержать 10-15 цифр")
    private String phone;

    private String pussport;

    @Min(value = 1, message = "Курс от 1 до 4")
    @Max(value = 4, message = "Курс от 1 до 4")
    private Integer course;

    private Long userId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSnils() { return snils; }
    public void setSnils(String snils) { this.snils = snils; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPussport() { return pussport; }
    public void setPussport(String pussport) { this.pussport = pussport; }
    public Integer getCourse() { return course; }
    public void setCourse(Integer course) { this.course = course; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}