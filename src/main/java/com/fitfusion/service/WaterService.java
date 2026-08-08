package com.fitfusion.service;

import com.fitfusion.entity.WaterLog;

import java.time.LocalDate;
import java.util.List;

public interface WaterService {
    WaterLog createWaterLog(WaterLog waterLog);
    WaterLog updateWaterLog(Long id,WaterLog waterLog);
    void deleteWaterLog(Long id);
    WaterLog getWaterLogById(Long id);
    List<WaterLog> getAllWaterLog();
    List<WaterLog> getWaterLogByUser(Long userId);
    List<WaterLog> getWaterLogsByDate(LocalDate logDate);
    List<WaterLog> getWaterLogsByUserAndDate(Long userId, LocalDate logDate);
}
