package com.example.qms.services.exam_paper;

import com.example.qms.dto.request.ExamPaperRequestDTO;
import com.example.qms.dto.response.ExamPaperResponseDTO;

import java.util.List;

public interface IExamPaperService {
    ExamPaperResponseDTO createExamPaper(ExamPaperRequestDTO requestDTO);
    List<ExamPaperResponseDTO> getAllExamPapers();
    List<ExamPaperResponseDTO> findByCreatedBy(String username);
    byte[] generatePdf(Long examPaperId);
    byte[] generateDocx(Long examPaperId);
}