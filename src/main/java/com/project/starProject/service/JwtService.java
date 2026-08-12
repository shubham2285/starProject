package com.project.starProject.service;

public interface JwtService {

    String generateToken(String email);

    boolean validateToken(String token);

    String extractUsername(String token);

}