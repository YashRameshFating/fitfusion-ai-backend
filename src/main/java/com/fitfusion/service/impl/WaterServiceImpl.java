package com.fitfusion.service.impl;

import com.fitfusion.entity.User;
import com.fitfusion.entity.WaterLog;
import com.fitfusion.exception.ResourceNotFoundException;
import com.fitfusion.repository.UserRepository;
import com.fitfusion.repository.WaterLogRepository;
import com.fitfusion.service.WaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WaterServiceImpl implements WaterService {
    private final WaterLogRepository waterLogRepository;
    private final UserRepository userRepository;

    @Override
    public WaterLog createWaterLog(WaterLog waterLog) {
        User user=userRepository.findById(waterLog.getUser().getId())
                .orElseThrow(()->new ResourceNotFoundException("User not found"));
        waterLog.setUser(user);

        if (waterLog.getLogDate() == null) {
            waterLog.setLogDate(LocalDate.now());
        }
        return waterLogRepository.save(waterLog);
    }

    @Override
    public WaterLog updateWaterLog(Long id, WaterLog waterLog) {
        WaterLog existingLog=waterLogRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("WaterLog not found"));
        existingLog.setLiters(waterLog.getLiters());
        existingLog.setLogDate(waterLog.getLogDate());

        return waterLogRepository.save(existingLog);
    }

    @Override
    public void deleteWaterLog(Long id) {
         WaterLog waterLog=waterLogRepository.findById(id)
                 .orElseThrow(()->new ResourceNotFoundException("WaterLog does not exists"));
         waterLogRepository.delete(waterLog);
    }

    @Override
    public WaterLog getWaterLogById(Long id) {

        return waterLogRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Water log not found"));
    }

    @Override
    public List<WaterLog> getAllWaterLog() {
        return waterLogRepository.findAll();
    }

    @Override
    public List<WaterLog> getWaterLogByUser(Long userId) {
         User user=userRepository.findById(userId)
                 .orElseThrow(()->new ResourceNotFoundException("user not found"));
        return waterLogRepository.findByUserId(userId);
    }

    @Override
    public List<WaterLog> getWaterLogsByDate(LocalDate logDate) {
        return waterLogRepository.findByLogDate(logDate);
    }

    @Override
    public List<WaterLog> getWaterLogsByUserAndDate(Long userId, LocalDate logDate) {
        User user=userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("User not found exception"));
        return waterLogRepository.findByUserIdAndLogDate(userId, logDate);
    }

}
