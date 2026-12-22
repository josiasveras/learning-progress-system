package com.app.lps.metrics;

import com.app.lps.task.TaskPaceProjection;
import com.app.lps.task.TaskProgressProjection;
import com.app.lps.task.TaskRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

@Service
public class MetricsService {

    private static final Set<DayOfWeek> DEFAULT_OFF_DAYS = Set.of(DayOfWeek.SUNDAY);

    private final TaskRepository taskRepository;

    public MetricsService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public MetricsTaskProgressResponse getGoalProgress(Long goalId) {
        TaskProgressProjection projection = taskRepository.findProgressByGoalId(goalId);

        long completed = (projection != null && projection.getCompletedTasks() != null)
                ? projection.getCompletedTasks()
                : 0L;

        long total = (projection != null && projection.getTotalTasks() != null)
                ? projection.getTotalTasks()
                : 0L;

        return MetricsTaskProgressResponse.of(goalId, completed, total);
    }

    public MetricsTaskPaceResponse getGoalPace(Long goalId, Set<DayOfWeek> offDays) {
        TaskPaceProjection projection = taskRepository.findPaceMetricsByGoalId(goalId);

        long completedTasks = projection != null && projection.getCompletedTasks() != null
                ? projection.getCompletedTasks()
                : 0L;
        if (completedTasks == 0L || projection.getLastCompletedDate() == null) {
            return new MetricsTaskPaceResponse(goalId, 0L, 0L, BigDecimal.ZERO, null, null);
        }

        LocalDate lastCompletedDate = projection.getLastCompletedDate().toLocalDate();
        LocalDate startDate = projection.getFirstCompletedStartDate() != null
                ? projection.getFirstCompletedStartDate().toLocalDate()
                : lastCompletedDate;

        if (startDate.isAfter(lastCompletedDate)) {
            startDate = lastCompletedDate;
        }

        long studyDays = StudyCalendar.countStudyDaysInclusive(startDate, lastCompletedDate, offDays != null ? offDays : DEFAULT_OFF_DAYS);

        BigDecimal pace = studyDays > 0L
                ? BigDecimal.valueOf(completedTasks)
                .divide(BigDecimal.valueOf(studyDays), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        return new MetricsTaskPaceResponse(goalId, completedTasks, studyDays, pace, startDate, lastCompletedDate);

    }
}
