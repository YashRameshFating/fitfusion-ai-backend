    package com.fitfusion.service.impl;

    import com.fitfusion.dto.response.DashBoardResponse;
    import com.fitfusion.entity.NutritionLog;
    import com.fitfusion.entity.WaterLog;
    import com.fitfusion.repository.GoalRepository;
    import com.fitfusion.repository.NutritionLogRepository;
    import com.fitfusion.repository.WaterLogRepository;
    import com.fitfusion.repository.WorkoutPlanRepository;
    import com.fitfusion.service.DashboardService;
    import lombok.RequiredArgsConstructor;
    import org.springframework.stereotype.Service;

    import java.time.LocalDate;
    import java.util.List;

    @Service
    @RequiredArgsConstructor
    public class DashboardServiceImpl implements DashboardService {

        private final WorkoutPlanRepository workoutPlanRepository;
        private final GoalRepository goalRepository;
        private final NutritionLogRepository nutritionLogRepository;
        private final WaterLogRepository waterLogRepository;


        @Override
        public DashBoardResponse getDashBoardResponse(Long id) {

            //1.count workouts
            long totalWorkouts=workoutPlanRepository.countByUserId(id);
            //2.Active goal
            long activeGoals=goalRepository.countByUserIdAndCompletedFalse(id);
            //3.Completed goals
            long completeGoals=goalRepository.countByUserIdAndCompletedTrue(id);
            //4.todays nutrition
            List<NutritionLog> nutritionLogs=nutritionLogRepository.findByUserIdAndLogDate(id, LocalDate.now());
            //5.Todays water
            List<WaterLog> waterLogs=waterLogRepository.findByUserIdAndLogDate(id,LocalDate.now());



            Integer calories=0;
            Double protein=0.0;
            Double carbs = 0.0;
            Double fat = 0.0;
            if(!nutritionLogs.isEmpty()){
                NutritionLog nutrition=nutritionLogs.get(0);
                calories = nutrition.getCalories();
                protein = nutrition.getProtein();
                carbs = nutrition.getCarbs();
                fat = nutrition.getFat();
            }


            Double water = 0.0;
            if (!waterLogs.isEmpty()) {

                WaterLog waterLog = waterLogs.get(0);

                water = waterLog.getLiters();
            }
           return DashBoardResponse.builder()
                   .userId(id)
                   .totalWorkouts(totalWorkouts)
                   .activeGoals(activeGoals)
                   .completedGoals(completeGoals)
                   .todayCalories(calories)
                   .todayProtein(protein)
                   .todayCarbs(carbs)
                   .todayFat(fat)
                   .todayWater(water)
                   .build();
        }
    }
