package com.project.starProject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.starProject.entity.PlantDetection;
import com.project.starProject.entity.User;

@Repository
public interface PlantDetectionRepository extends JpaRepository<PlantDetection, Long> {

    List<PlantDetection> findByUser(User user);

    List<PlantDetection> findByPlantName(String plantName);

    List<PlantDetection> findByDiseaseName(String diseaseName);

}