package com.project.starProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.project.starProject.dto.UploadResponse;
import com.project.starProject.service.StorageService;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin(origins = "*")
public class UploadController {

    @Autowired
    private StorageService storageService;

    @PostMapping
    public ResponseEntity<UploadResponse> uploadImage(
            @RequestParam("image") MultipartFile image) {

        String fileUrl = storageService.uploadImage(image);

        UploadResponse response = new UploadResponse();

        response.setFileName(image.getOriginalFilename());
        response.setFileUrl(fileUrl);
        response.setMessage("Image Uploaded Successfully");

        return ResponseEntity.ok(response);
    
    }
}