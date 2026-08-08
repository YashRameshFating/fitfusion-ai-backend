package com.fitfusion.controller;

import com.fitfusion.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ai")
public class AIController {
    private final AIService aiService;

    @PostMapping("/chat")
    public ResponseEntity<String>  chat(@RequestBody Map<String,String> request){
        return ResponseEntity.ok(
                aiService.chat(request.get("prompt"))
        );

    }
    @PostMapping("/workout")
    public ResponseEntity<String> workout(
            @RequestBody Map<String,String> request){

        return ResponseEntity.ok(
                aiService.generateWorkout(request.get("prompt"))
        );
    }

    @PostMapping("/diet")
    public ResponseEntity<String> diet(
            @RequestBody Map<String,String> request){

        return ResponseEntity.ok(
                aiService.generateDiet(request.get("prompt"))
        );
    }

}
