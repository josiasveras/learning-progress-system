package com.app.lps.metrics;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Set;

public final class StudyCalendar {
    private StudyCalendar() {

    }

    public static long countStudyDaysInclusive(
            LocalDate startInclusive,
            LocalDate endInclusive,
            Set<DayOfWeek> offDays
    ) {
        if (startInclusive == null || endInclusive == null || endInclusive.isBefore(startInclusive)) {
            return 0L;
        }
        Set<DayOfWeek> excluded = Objects.requireNonNullElse(offDays, Set.of());

        long count = 0;
        LocalDate current = startInclusive;
        while (!current.isAfter(endInclusive)) {
            if (!excluded.contains(current.getDayOfWeek())) {
                count++;
            }
            current = current.plusDays(1);
        }
        return count;
    }
}
