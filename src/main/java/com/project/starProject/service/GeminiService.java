package com.project.starProject.service;

import com.project.starProject.dto.PlantDetectionResponse;

public interface GeminiService {

    PlantDetectionResponse analyzePlant(String imagePath);

}