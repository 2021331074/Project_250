package com.example.qms.repository;

import com.example.qms.models.Image;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImageRepository extends JpaRepository<Image, Long> {

    List<Image> findByQuestionId(Long questionId);

    void deleteByQuestionId(Long questionId);

    void deleteByUrl(String url);
}