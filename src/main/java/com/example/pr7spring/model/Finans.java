package com.example.pr7spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "finances")
public class Finans {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_finans")
    private Long idFinans;

    @NotNull(message = "Сумма не может быть пустой")
    @DecimalMin(value = "0.00", message = "Сумма не может быть отрицательной")
    private BigDecimal colVoDeneg;

    public Long getIdFinans() { return idFinans; }
    public void setIdFinans(Long idFinans) { this.idFinans = idFinans; }
    public BigDecimal getColVoDeneg() { return colVoDeneg; }
    public void setColVoDeneg(BigDecimal colVoDeneg) { this.colVoDeneg = colVoDeneg; }
}