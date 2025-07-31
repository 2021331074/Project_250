package com.example.qms.repository;

import com.example.qms.models.ExamPaperQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamPaperQuestionRepository extends JpaRepository<ExamPaperQuestion, Long> {
}