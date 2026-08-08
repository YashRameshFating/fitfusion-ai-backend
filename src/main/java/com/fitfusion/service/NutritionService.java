package com.fitfusion.service;

import com.fitfusion.entity.NutritionLog;

import java.time.LocalDate;
import java.util.List;

public interface NutritionService {
    NutritionLog createNutritionLog(NutritionLog nutritionLog);
    NutritionLog updateNutritionLog(Long id,NutritionLog nutritionLog);
    void deleteNutritionLog(Long id);
    NutritionLog getNutritionLogById(Long id);
    List<NutritionLog> getAllNutritionLogs();
    List<NutritionLog> getNutritionLogsByUser(Long userId);
    List<NutritionLog> getNutritionLogByLocalDate(LocalDate localDate);
    List<NutritionLog> getNutritionLogByUserAndDate(Long userId,LocalDate localDate);

}
