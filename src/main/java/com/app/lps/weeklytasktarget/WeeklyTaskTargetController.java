package com.app.lps.weeklytasktarget;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/lps/api")
public class WeeklyTaskTargetController {

    private final WeeklyTaskTargetService weeklyTaskTargetService;

    public WeeklyTaskTargetController(WeeklyTaskTargetService weeklyTaskTargetService) {
        this.weeklyTaskTargetService = weeklyTaskTargetService;
    }

    @PutMapping("/v1/goals/{goalId}/weekly-task-targets")
    public ResponseEntity<WeeklyTaskTargetResponse> updateWeeklyTaskTargetById(@PathVariable Long goalId, @RequestBody @Valid WeeklyTaskTargetRequest weeklyTaskTargetRequest) {
        WeeklyTaskTargetResponse weeklyTaskTargetResponse = weeklyTaskTargetService.upsertWeeklyTaskTarget(goalId, weeklyTaskTargetRequest);
        return ResponseEntity.ok(weeklyTaskTargetResponse);
    }

    @GetMapping("/v1/goals/{goalId}/weekly-task-targets")
    public ResponseEntity<WeeklyTaskTargetResponse> getWeeklyTaskTargetById(@PathVariable Long goalId, @RequestParam(required = false) LocalDate weekStartDate) {
        WeeklyTaskTargetResponse weeklyTaskTargetResponse = weeklyTaskTargetService.getWeeklyTaskTargetByGoalIdAndWeekStartDate(goalId, weekStartDate);
        return ResponseEntity.ok(weeklyTaskTargetResponse);
    }

    @GetMapping("/v1/goals/{goalId}/weekly-task-targets/progress")
    public ResponseEntity<WeeklyProgressSummary> getWeeklyProgress(@PathVariable Long goalId, @RequestParam(required = false) LocalDate weekStartDate) {
        WeeklyProgressSummary weeklyProgressSummary = weeklyTaskTargetService.getWeeklyProgress(goalId, weekStartDate);
        return ResponseEntity.ok(weeklyProgressSummary);
    }
}