package com.project.starProject.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.starProject.dto.PlantDetectionResponse;
import com.project.starProject.service.AIService;
import com.project.starProject.service.GeminiService;

@Service
public class AIServiceImpl implements AIService {

    @Autowired
    private GeminiService geminiService;

    @Override
    public PlantDetectionResponse predictDisease(String imagePath) {
        // Direct call to Gemini Service
        return geminiService.analyzePlant(imagePath);
    }
}