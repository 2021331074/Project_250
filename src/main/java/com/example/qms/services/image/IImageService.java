package com.example.qms.services.image;

import com.example.qms.dto.request.ImageRequestDTO;
import com.example.qms.dto.response.ImageResponseDTO;

import java.io.IOException;
import java.util.List;


public interface IImageService {

    ImageResponseDTO createImage(ImageRequestDTO imageRequestDTO) throws IOException;

    ImageResponseDTO getImageById(Long id);

    List<ImageResponseDTO> getAllImages();

    ImageResponseDTO updateImage(Long id, ImageRequestDTO imageRequestDTO) throws IOException;

    void deleteImage(Long id);

    List<ImageResponseDTO> getImagesByQuestionId(Long questionId); // New method to fetch images by question ID

    void deleteImageByUrl(String imageUrl);

    void deleteByQuestionId(Long questionId);
}