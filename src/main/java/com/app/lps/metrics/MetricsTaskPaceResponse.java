package com.app.lps.metrics;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MetricsTaskPaceResponse(
        Long goalId,
        ActualPace actual,
        RequiredPace required
) {
    public record ActualPace(
            long completedTasks,
            long studyDays,
            BigDecimal pace,
            LocalDate startDate,
            LocalDate endDate
    ) { }

    public record RequiredPace(
            long pendingTasks,
            long studyDays,
            BigDecimal pace,
            LocalDate startDate,
            LocalDate endDate
    ) { }
}