package com.fitfusion.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashBoardResponse {

    private Long userId;

    private Long totalWorkouts;

    private Long activeGoals;

    private Long completedGoals;

    private Integer todayCalories;

    private Double todayProtein;

    private Double todayCarbs;

    private Double todayFat;

    private Double todayWater;

}
