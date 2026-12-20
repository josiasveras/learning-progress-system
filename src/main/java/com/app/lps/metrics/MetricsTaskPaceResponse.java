package com.app.lps.metrics;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MetricsTaskPaceResponse(
        Long goalId,
        long completedTasks,
        long studyDays,
        BigDecimal pacePerStudyDay,
        LocalDate startDate,
        LocalDate lastCompletedDate
) { }
