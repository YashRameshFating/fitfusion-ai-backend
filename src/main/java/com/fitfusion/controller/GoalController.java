package com.fitfusion.controller;

import com.fitfusion.entity.Goal;
import com.fitfusion.service.GoalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/goals")
public class GoalController {

   public final GoalService goalService;

   @PostMapping
   public ResponseEntity<Goal> createGoal(@RequestBody Goal goal){
       return ResponseEntity.status(HttpStatus.CREATED)
               .body(goalService.createGoal(goal));
   }

   @PutMapping("/{id}")
   public ResponseEntity<Goal> updateGoal(@PathVariable Long id,@RequestBody Goal goal){
       return ResponseEntity.ok(goalService.updateGoal(id,goal));
   }

   @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGoal(@PathVariable Long id, @RequestBody Goal goal){
       goalService.deleteGoal(id);
       return ResponseEntity.ok("Goal deleted Successfully");
   }
    @GetMapping("/{id}")
   public ResponseEntity<Goal> getGoalById(@PathVariable Long id){
       return ResponseEntity.ok(goalService.getGoalById(id));
   }
   @GetMapping
    public ResponseEntity<List<Goal>> getAllGoals(){
       return ResponseEntity.ok(goalService.getAllGoals());
   }
   @GetMapping("/user/{userId}")
    public ResponseEntity<List<Goal>> getGoalByUserId(@PathVariable Long userId){
       return ResponseEntity.ok(goalService.getGoalsByUser(userId));
   }
}
