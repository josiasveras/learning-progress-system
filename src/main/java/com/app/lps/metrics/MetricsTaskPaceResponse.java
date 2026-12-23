package com.app.lps.metrics;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MetricsTaskPaceResponse(
        Long goalId,
        //TODO: Set<DayOfWeek> appliedOffDays, (?)
        ActualPace actual
        //TODO: RequiredPace required
) {
    public record ActualPace(
            long completedTasks,
            long studyDays,
            BigDecimal pace,
            LocalDate startDate,
            LocalDate endDate
    ) { }
}
