package com.app.lps.studysession;

import com.app.lps.enums.Comprehension;
import com.app.lps.enums.Difficulty;

import java.time.LocalDate;

public record StudySessionRequest(
        Long taskId,
        LocalDate date,
        Integer durationMinutes,
        Comprehension comprehension,
        Difficulty difficulty,
        String note
) { }
