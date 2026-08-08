package com.fitfusion.controller;

import com.fitfusion.dto.response.DashBoardResponse;
import com.fitfusion.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary/{userId}")
    public ResponseEntity<DashBoardResponse> getDashboardSummary(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                dashboardService.getDashBoardResponse(userId)
        );
    }
}