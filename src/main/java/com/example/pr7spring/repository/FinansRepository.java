package com.example.pr7spring.repository;

import com.example.pr7spring.model.Finans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinansRepository extends JpaRepository<Finans, Long> {
}