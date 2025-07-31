package com.example.qms.services.classLevel;

import com.example.qms.dto.request.ClassLevelRequestDTO;
import com.example.qms.dto.response.ClassLevelResponseDTO;

import java.util.List;

public interface IClassLevelService {
    // Create a new ClassLevel
    ClassLevelResponseDTO createClassLevel(ClassLevelRequestDTO classLevelRequestDTO);

    // Get all ClassLevels
    List<ClassLevelResponseDTO> getAllClassLevels();

    // Get a ClassLevel by ID
    ClassLevelResponseDTO getClassLevelById(Long id);

    // Update a ClassLevel
    ClassLevelResponseDTO updateClassLevel(Long id, ClassLevelRequestDTO classLevelRequestDTO);

    // Delete a ClassLevel
    void deleteClassLevel(Long id);
}