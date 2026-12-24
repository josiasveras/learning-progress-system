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
        TaskPaceProjection actualPaceProjection = taskRepository.findActualPaceMetricsByGoalId(goalId);

        MetricsTaskPaceResponse.ActualPace actual = calculateActualPace(actualPaceProjection, goalId, offDays);

        return new MetricsTaskPaceResponse(goalId, actual);

    }

    private MetricsTaskPaceResponse.ActualPace calculateActualPace(TaskPaceProjection actualPaceProjection, Long goalId, Set<DayOfWeek> offDays) {

        long completedTasks = actualPaceProjection != null && actualPaceProjection.getCompletedTasks() != null
                ? actualPaceProjection.getCompletedTasks()
                : 0L;
        if (completedTasks == 0L || actualPaceProjection.getLastCompletedDate() == null) {
            return new MetricsTaskPaceResponse(
                    goalId,
                    new MetricsTaskPaceResponse.ActualPace(
                            0L,
                            0L,
                            BigDecimal.ZERO,
                            null,
                            null
                    )
            ).actual();
        }

        LocalDate actualEndDate = actualPaceProjection.getLastCompletedDate().toLocalDate();
        LocalDate actualStartDate = actualPaceProjection.getFirstCompletedStartDate() != null
                ? actualPaceProjection.getFirstCompletedStartDate().toLocalDate()
                : actualEndDate;

        if (actualStartDate.isAfter(actualEndDate)) {
            actualStartDate = actualEndDate;
        }

        long actualStudyDays = StudyCalendar.countStudyDaysInclusive(actualStartDate, actualEndDate, offDays != null ? offDays : DEFAULT_OFF_DAYS);

        BigDecimal actualPace = actualStudyDays > 0L
                ? BigDecimal.valueOf(completedTasks)
                .divide(BigDecimal.valueOf(actualStudyDays), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        return new MetricsTaskPaceResponse.ActualPace(
                completedTasks,
                actualStudyDays,
                actualPace,
                actualStartDate,
                actualEndDate
        );
    }
}
