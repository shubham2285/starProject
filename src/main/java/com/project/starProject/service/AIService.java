package com.project.starProject.service;

import com.project.starProject.dto.PlantDetectionResponse;

public interface AIService {

    PlantDetectionResponse predictDisease(String imagePath);

}