package com.fitfusion.controller;

import com.fitfusion.entity.WaterLog;
import com.fitfusion.service.WaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/water")
public class WaterController {

    private final WaterService waterService;

    @PostMapping
    public ResponseEntity<WaterLog> createWaterLog(@RequestBody WaterLog waterLog){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(waterService.createWaterLog(waterLog));
    }
    @PutMapping("/{id}")
    public ResponseEntity<WaterLog> updateWaterlog(@PathVariable Long id,@RequestBody WaterLog waterLog){
        return ResponseEntity.ok(waterService.updateWaterLog(id,waterLog));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWaterlog(@PathVariable Long id){
        waterService.deleteWaterLog(id);
        return ResponseEntity.ok("WaterLog deleted Successfully");
    }
    @GetMapping("/{id}")
    public ResponseEntity<WaterLog> getWaterLogById(@PathVariable Long id){
        return ResponseEntity.ok(waterService.getWaterLogById(id));
    }
    @GetMapping
    public ResponseEntity<List<WaterLog>> getAllWaterLogs() {

        return ResponseEntity.ok(waterService.getAllWaterLog());
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WaterLog>> getWaterLogsByUser(@PathVariable Long userId) {

        return ResponseEntity.ok(waterService.getWaterLogByUser(userId));
    }

    @GetMapping("/date/{logDate}")
    public ResponseEntity<List<WaterLog>> getWaterLogsByDate(@PathVariable LocalDate logDate) {

        return ResponseEntity.ok(waterService.getWaterLogsByDate(logDate));
    }

    @GetMapping("/user/{userId}/date/{logDate}")
    public ResponseEntity<List<WaterLog>> getWaterLogsByUserAndDate(
            @PathVariable Long userId,
            @PathVariable LocalDate logDate) {

        return ResponseEntity.ok(
                waterService.getWaterLogsByUserAndDate(userId, logDate));
    }
}
