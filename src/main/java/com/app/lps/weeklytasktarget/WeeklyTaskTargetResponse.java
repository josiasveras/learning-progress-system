package com.app.lps.weeklytasktarget;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record WeeklyTaskTargetResponse(
        Long id,
        Long goalId,
        LocalDate weekStartDate,
        Integer targetTasks,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) { }