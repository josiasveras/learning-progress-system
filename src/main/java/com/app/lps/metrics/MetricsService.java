package com.app.lps.metrics;

import com.app.lps.task.TaskProgressProjection;
import com.app.lps.task.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class MetricsService {

    private final TaskRepository taskRepository;

    public MetricsService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public MetricsResponse getGoalProgress(Long goalId) {
        TaskProgressProjection projection = taskRepository.findProgressByGoalId(goalId);

        long completed = (projection != null && projection.getCompletedTasks() != null)
                ? projection.getCompletedTasks()
                : 0L;

        long total = (projection != null && projection.getTotalTasks() != null)
                ? projection.getTotalTasks()
                : 0L;

        return MetricsResponse.of(goalId, completed, total);
    }

}
