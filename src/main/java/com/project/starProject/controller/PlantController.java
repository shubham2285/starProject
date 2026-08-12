package com.project.starProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.project.starProject.entity.PlantDetection;
import com.project.starProject.service.PlantService;

@RestController
@RequestMapping("/api/plants")
public class PlantController {

    @GetMapping("/test")
    public String test() {
        return "Working";
    }

    @Autowired
    private PlantService plantService;

    @PostMapping("/detect")
    public ResponseEntity<PlantDetection> detectPlant(
            @RequestParam("image") MultipartFile image) {

        System.out.println("CONTROLLER HIT");

        PlantDetection result = plantService.detectPlant(image);

        return ResponseEntity.ok(result);
    }
}