package com.app.lps.weeklytasktarget;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;

public final class WeeklyWindow {

    private WeeklyWindow() {
    }

    public record WeeklyWindowRange(
            LocalDate startDate,
            LocalDate inclusiveEndDate,
            LocalDate exclusiveEndDate,
            int weekNumber,
            int weekYear
    ) {}

    public static LocalDate normalizeToStartOfWeek(LocalDate date) {
        if (date == null) {
            date = LocalDate.now();
        }
        return date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }

    public static WeeklyWindowRange of(LocalDate referenceDate) {
        LocalDate startOfWeek = normalizeToStartOfWeek(referenceDate);
        LocalDate inclusiveEndOfWeek = startOfWeek.plusDays(6);
        LocalDate exclusiveEndOfWeek = inclusiveEndOfWeek.plusDays(1);

        int weekNumber = startOfWeek.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
        int weekYear = startOfWeek.get(IsoFields.WEEK_BASED_YEAR);

        return new WeeklyWindowRange(startOfWeek, inclusiveEndOfWeek, exclusiveEndOfWeek, weekNumber, weekYear);
    }
}