package com.fitfusion.repository;

import com.fitfusion.entity.NutritionLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface NutritionLogRepository extends JpaRepository<NutritionLog, Long> {

    List<NutritionLog> findByUserId(Long userId);
    List<NutritionLog> findByLogDate(LocalDate logDate);
    List<NutritionLog> findByUserIdAndLogDate(Long userId,LocalDate logDate);

}