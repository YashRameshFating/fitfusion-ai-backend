package com.fitfusion.controller;

import com.fitfusion.entity.NutritionLog;
import com.fitfusion.service.NutritionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/nutrition")
public class NutritionController {

    private final NutritionService nutritionService;

    @PostMapping
    public ResponseEntity<NutritionLog> createNutrition(@RequestBody NutritionLog nutritionLog){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nutritionService.createNutritionLog(nutritionLog));

    }

    @PutMapping("/{id}")
    public ResponseEntity<NutritionLog> updateNutrition(@PathVariable Long id,@RequestBody NutritionLog nutritionLog){
        return ResponseEntity.ok(nutritionService.updateNutritionLog(id,nutritionLog));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNutrition(@PathVariable Long id){
        nutritionService.deleteNutritionLog(id);
        return ResponseEntity.ok("Nutrion log deleted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<NutritionLog> getNutritionLogById(@PathVariable Long id){
        return ResponseEntity.ok(nutritionService.getNutritionLogById(id));
    }
    @GetMapping
    public ResponseEntity<List<NutritionLog>> getAllNutritionLogs(){
          return ResponseEntity.ok( nutritionService.getAllNutritionLogs());
    }
    @GetMapping("/date/{localDate}")
    public ResponseEntity<List<NutritionLog>> getNutritionLogByLocalDate(@PathVariable LocalDate localDate){
          return ResponseEntity.ok(nutritionService.getNutritionLogByLocalDate(localDate));
    }
    @GetMapping("/user/{userId}/date/{localDate}")
    public ResponseEntity<List<NutritionLog>> getNutritionLogsByUserAndDate(
            @PathVariable Long userId,
            @PathVariable LocalDate localDate) {

        return ResponseEntity.ok(
                nutritionService.getNutritionLogByUserAndDate(userId, localDate)
        );
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NutritionLog>> getNutritionLogsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                nutritionService.getNutritionLogsByUser(userId)
        );
    }
}
