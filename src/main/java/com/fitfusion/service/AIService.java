package com.fitfusion.service;

public interface AIService {
    String generateWorkout(String prompt);
    String generateDiet(String prompt);
    String chat(String prompt);
}
