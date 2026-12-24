package com.app.lps.task;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface TaskPaceProjection {
    Long getCompletedTasks();
    LocalDateTime getFirstCompletedStartDate();
    LocalDateTime getLastCompletedDate();
    Long getPendingTasks();
    LocalDateTime getFirstPendingTaskStartDate();
    LocalDate getGoalTargetEndDate();
}
