package com.app.lps.task;

import java.time.LocalDateTime;

public interface TaskPaceProjection {
    Long getCompletedTasks();
    LocalDateTime getFirstStartDate();
    LocalDateTime getLastCompletedDate();
}
