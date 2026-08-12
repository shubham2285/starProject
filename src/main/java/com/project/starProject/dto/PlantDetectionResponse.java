package com.project.starProject.dto;

public class PlantDetectionResponse {

    private String plantName;
    private String diseaseName;
    private Double confidence;
    private String imageUrl;

    private String organicRemedy;
    private String chemicalRemedy;
    private String prevention;

    public PlantDetectionResponse() {
    }

    public String getPlantName() {
        return plantName;
    }

    public void setPlantName(String plantName) {
        this.plantName = plantName;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public Double getConfidence() {
        return confidence;
    }

    public void setConfidence(Double confidence) {
        this.confidence = confidence;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getOrganicRemedy() {
        return organicRemedy;
    }

    public void setOrganicRemedy(String organicRemedy) {
        this.organicRemedy = organicRemedy;
    }

    public String getChemicalRemedy() {
        return chemicalRemedy;
    }

    public void setChemicalRemedy(String chemicalRemedy) {
        this.chemicalRemedy = chemicalRemedy;
    }

    public String getPrevention() {
        return prevention;
    }

    public void setPrevention(String prevention) {
        this.prevention = prevention;
    }
}