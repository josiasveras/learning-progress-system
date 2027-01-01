package com.app.lps.weeklytasktarget;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record WeeklyTaskTargetRequest(
        @NotNull
        LocalDate weekStartDate,

        @NotNull
        @Min(1)
        Integer targetTasks
) { }