package com.project.starProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.starProject.entity.PlantDetection;
import com.project.starProject.repository.PlantDetectionRepository;

@RestController
@RequestMapping("/api/history")
@CrossOrigin(origins = "*")
public class HistoryController {

    @Autowired
    private PlantDetectionRepository plantRepository;

    // Get all detection history
    @GetMapping
    public ResponseEntity<List<PlantDetection>> getHistory() {

        return ResponseEntity.ok(plantRepository.findAll());
    }

    // Get history by ID
    @GetMapping("/{id}")
    public ResponseEntity<PlantDetection> getHistoryById(
            @PathVariable Long id) {

        PlantDetection plant = plantRepository.findById(id).orElse(null);

        if (plant == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(plant);
    }

    // Delete history
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteHistory(
            @PathVariable Long id) {

        if (!plantRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        plantRepository.deleteById(id);

        return ResponseEntity.ok("History Deleted Successfully");
    }
}