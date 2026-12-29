package com.app.lps.weeklytasktarget;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lps/api")
public class WeeklyTaskTargetController {

    private final WeeklyTaskTargetService weeklyTaskTargetService;

    public WeeklyTaskTargetController(WeeklyTaskTargetService weeklyTaskTargetService) {
        this.weeklyTaskTargetService = weeklyTaskTargetService;
    }

    @PutMapping("/v1/goals/{goalId}/weekly-task-targets")
    public ResponseEntity<WeeklyTaskTargetResponse> updateWeeklyTaskTargetById(@PathVariable Long goalId, @RequestBody WeeklyTaskTargetRequest weeklyTaskTargetRequest) {
        WeeklyTaskTargetResponse weeklyTaskTargetResponse = weeklyTaskTargetService.upsertWeeklyTaskTarget(goalId, weeklyTaskTargetRequest);
        return ResponseEntity.ok(weeklyTaskTargetResponse);
    }
}