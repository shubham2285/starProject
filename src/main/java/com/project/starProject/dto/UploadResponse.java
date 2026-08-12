package com.project.starProject.dto;

public class UploadResponse {

    private String fileName;
    private String fileUrl;
    private String message;

    public UploadResponse() {
    }

    public UploadResponse(String fileName, String fileUrl, String message) {
        this.fileName = fileName;
        this.fileUrl = fileUrl;
        this.message = message;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}