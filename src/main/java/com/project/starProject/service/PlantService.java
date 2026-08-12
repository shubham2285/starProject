package com.project.starProject.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.project.starProject.entity.PlantDetection;

public interface PlantService {

    // Detect plant disease from uploaded image
    PlantDetection detectPlant(MultipartFile image);

    // Get all detection history
    List<PlantDetection> getAllHistory();

    // Get a single detection by ID
    PlantDetection getHistory(Long id);

    // Delete a detection by ID
    void deleteHistory(Long id);

}