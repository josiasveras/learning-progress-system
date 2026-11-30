package com.app.lps.studysession;

import com.app.lps.enums.Comprehension;
import com.app.lps.enums.Difficulty;
import com.app.lps.goal.TaskSummaryResponse;

import java.time.LocalDateTime;
import java.util.Date;

public record StudySessionResponse(
        Long id,
        TaskSummaryResponse task,
        Date date,
        Integer durationMinutes,
        Comprehension comprehension,
        Difficulty difficulty,
        String note,
        LocalDateTime createdAt
) {
}
