package com.app.lps.metrics;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.Set;

@RestController
@RequestMapping("/lps/api")
public class MetricsController {

    private final MetricsService metricsService;

    public MetricsController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }

    @GetMapping("/v1/goals/{goalId}/metrics/progress")
    public ResponseEntity<MetricsTaskProgressResponse> getGoalProgress(@PathVariable Long goalId) {
        return ResponseEntity.ok(metricsService.getGoalProgress(goalId));
    }

    @GetMapping("/v1/goals/{goalId}/metrics/pace")
    public ResponseEntity<MetricsTaskPaceResponse> getGoalPace(@PathVariable Long goalId, @RequestParam(required = false) Set<DayOfWeek> offDays) {
        return ResponseEntity.ok(metricsService.getGoalPace(goalId, offDays));
    }
}
