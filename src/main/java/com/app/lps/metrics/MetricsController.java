package com.app.lps.metrics;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public ResponseEntity<MetricsTaskPaceResponse> getGoalPace(@PathVariable Long goalId) {
        return ResponseEntity.ok(metricsService.getGoalPace(goalId));
    }
}
