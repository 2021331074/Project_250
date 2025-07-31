package com.example.qms.services.difficultyLevel;

import com.example.qms.dto.request.DifficultyLevelRequestDTO;
import com.example.qms.dto.response.DifficultyLevelResponseDTO;

import java.util.List;

public interface IDifficultyLevelService {
    // Create a new DifficultyLevel
    DifficultyLevelResponseDTO createDifficultyLevel(DifficultyLevelRequestDTO difficultyLevelRequestDTO);

    // Get all DifficultyLevels
    List<DifficultyLevelResponseDTO> getAllDifficultyLevels();

    // Get a DifficultyLevel by ID
    DifficultyLevelResponseDTO getDifficultyLevelById(Long id);

    // Update a DifficultyLevel
    DifficultyLevelResponseDTO updateDifficultyLevel(Long id, DifficultyLevelRequestDTO difficultyLevelRequestDTO);

    // Delete a DifficultyLevel
    void deleteDifficultyLevel(Long id);
}