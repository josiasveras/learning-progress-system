package com.app.lps.weeklytasktarget;

import com.app.lps.enums.TargetSource;

import java.time.LocalDate;

public record WeeklyProgressSummary(
        LocalDate weekStartDate,
        LocalDate weekEndDate,
        int weekNumber,
        int weekYear,
        Integer targetTasks,
        long completedTasks,
        Long marginTasks,
        TargetSource source
) { }