package com.fitfusion.service.impl;


import com.fitfusion.entity.NutritionLog;
import com.fitfusion.entity.User;
import com.fitfusion.exception.ResourceNotFoundException;
import com.fitfusion.repository.NutritionLogRepository;
import com.fitfusion.repository.UserRepository;
import com.fitfusion.service.NutritionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NutritionServiceImpl implements NutritionService {

    private final NutritionLogRepository nutritionLogRepository;
    private final UserRepository userRepository;


    @Override
    public NutritionLog createNutritionLog(NutritionLog nutritionLog) {
        User user=userRepository.findById(nutritionLog.getUser().getId())
                .orElseThrow(()->new ResourceNotFoundException("User not found"));
        nutritionLog.setUser(user);
        if (nutritionLog.getLogDate() == null) {
            nutritionLog.setLogDate(LocalDate.now());
        }
        return nutritionLogRepository.save(nutritionLog);
    }

    @Override
    public NutritionLog updateNutritionLog(Long id, NutritionLog nutritionLog) {
        NutritionLog nutrition=nutritionLogRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Nutrition Log not found"));
        nutrition.setCalories(nutritionLog.getCalories());
        nutrition.setFat(nutritionLog.getFat());
        nutrition.setCarbs(nutritionLog.getCarbs());
        nutrition.setProtein(nutritionLog.getProtein());
        nutrition.setLogDate(nutritionLog.getLogDate());

        return nutritionLogRepository.save(nutrition);
    }

    @Override
    public void deleteNutritionLog(Long id) {
       NutritionLog nutritionLog= nutritionLogRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Nutrition LogNot found"));
        nutritionLogRepository.delete(nutritionLog);
    }

    @Override
    public NutritionLog getNutritionLogById(Long id) {
        NutritionLog nutritionLog= nutritionLogRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Nutrition LogNot found"));

        return nutritionLog;
    }

    @Override
    public List<NutritionLog> getAllNutritionLogs() {
        return nutritionLogRepository.findAll();
    }

    @Override
    public List<NutritionLog> getNutritionLogsByUser(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("user not found"));

        return nutritionLogRepository.findByUserId(userId);
    }

    @Override
    public List<NutritionLog> getNutritionLogByLocalDate(LocalDate localDate) {
        return nutritionLogRepository.findByLogDate(localDate);
    }

    @Override
    public List<NutritionLog> getNutritionLogByUserAndDate(Long userId, LocalDate localDate) {
        userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("Usr not found"));
        return nutritionLogRepository.findByUserIdAndLogDate(userId,localDate);
    }
}
