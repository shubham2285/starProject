package com.project.starProject.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.project.starProject.dto.PlantDetectionResponse;
import com.project.starProject.entity.PlantDetection;
import com.project.starProject.repository.PlantDetectionRepository;
import com.project.starProject.service.AIService;
import com.project.starProject.service.PlantService;
import com.project.starProject.service.StorageService;

@Service
public class PlantServiceImpl implements PlantService {

    @Autowired
    private StorageService storageService;

    @Autowired
    private AIService aiService;

    @Autowired
    private PlantDetectionRepository plantRepository;

    @Override
    public PlantDetection detectPlant(MultipartFile image) {

        // 1. Upload and save image locally
        String imagePath = storageService.uploadImage(image);

        // 2. Predict disease using Gemini Vision AI
        PlantDetectionResponse aiResult = aiService.predictDisease(imagePath);

        // 3. Map result to Entity and save to MariaDB
        PlantDetection plant = new PlantDetection();
        plant.setPlantName(aiResult.getPlantName() != null ? aiResult.getPlantName() : "Crop");
        plant.setDiseaseName(aiResult.getDiseaseName() != null ? aiResult.getDiseaseName() : "Leaf Inspection");
        plant.setConfidence(aiResult.getConfidence() != 0 ? aiResult.getConfidence() : 95.0);
        plant.setImageUrl(imagePath);

        plant.setTreatment(
                "Organic Remedy: " + (aiResult.getOrganicRemedy() != null ? aiResult.getOrganicRemedy() : "Apply Neem Oil spray.")
                + "\n\nChemical Remedy: " + (aiResult.getChemicalRemedy() != null ? aiResult.getChemicalRemedy() : "Apply Copper Oxychloride.")
                + "\n\nPrevention: " + (aiResult.getPrevention() != null ? aiResult.getPrevention() : "Maintain regular field hygiene.")
        );

        return plantRepository.save(plant);
    }

    @Override
    public List<PlantDetection> getAllHistory() {
        return plantRepository.findAll();
    }

    @Override
    public PlantDetection getHistory(Long id) {
        return plantRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteHistory(Long id) {
        plantRepository.deleteById(id);
    }
}