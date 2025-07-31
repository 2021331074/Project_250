package com.example.qms.repository;

import com.example.qms.models.ClassLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClassLevelRepository extends JpaRepository<ClassLevel, Long> {
    // Find by name (useful for validation)
    boolean existsByName(String name);
}