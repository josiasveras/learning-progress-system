package com.app.lps.metrics;

import com.app.lps.task.TaskPaceProjection;
import com.app.lps.task.TaskProgressProjection;
import com.app.lps.task.TaskRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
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
        TaskPaceProjection requiredPaceProjection = taskRepository.findRequiredPaceMetricsByGoalId(goalId);

        MetricsTaskPaceResponse.ActualPace actual = calculateActualPace(actualPaceProjection, goalId, offDays);
        MetricsTaskPaceResponse.RequiredPace required = calculateRequiredPace(requiredPaceProjection, goalId, offDays);

        return new MetricsTaskPaceResponse(goalId, actual, required);

    }

    private MetricsTaskPaceResponse.ActualPace calculateActualPace(TaskPaceProjection actualPaceProjection, Long goalId, Set<DayOfWeek> offDays) {

        long completedTasks = actualPaceProjection != null && actualPaceProjection.getCompletedTasks() != null
                ? actualPaceProjection.getCompletedTasks()
                : 0L;
        if (completedTasks == 0L || actualPaceProjection.getLastCompletedDate() == null) {
            return new MetricsTaskPaceResponse.ActualPace(
                    0L,
                    0L,
                    BigDecimal.ZERO,
                    null,
                    null
            );
        }

        LocalDate actualEndDate = actualPaceProjection.getLastCompletedDate().toLocalDate();
        LocalDate actualStartDate = actualPaceProjection.getFirstCompletedStartDate() != null
                ? actualPaceProjection.getFirstCompletedStartDate()
                .atZone(ZoneId.systemDefault())
                .withZoneSameInstant(ZoneOffset.UTC)
                .toLocalDate()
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

    private MetricsTaskPaceResponse.RequiredPace calculateRequiredPace(TaskPaceProjection requiredPaceProjection, Long goalId, Set<DayOfWeek> offDays) {

        long pendingTasks = requiredPaceProjection != null && requiredPaceProjection.getPendingTasks() != null
                ? requiredPaceProjection.getPendingTasks()
                : 0L;
        if (pendingTasks == 0L || requiredPaceProjection.getGoalTargetEndDate() == null) {
            return new MetricsTaskPaceResponse.RequiredPace(
                    0L,
                    0L,
                    BigDecimal.ZERO,
                    null,
                    null
            );
        }

        LocalDate requiredEndDate = requiredPaceProjection.getGoalTargetEndDate();
        LocalDate requiredStartDate = requiredPaceProjection.getFirstPendingTaskStartDate() != null
                ? requiredPaceProjection.getFirstPendingTaskStartDate()
                .atZone(ZoneId.systemDefault())
                .withZoneSameInstant(ZoneOffset.UTC)
                .toLocalDate()
                : requiredEndDate;

        if (requiredStartDate.isAfter(requiredEndDate)) {
            requiredStartDate = requiredEndDate;
        }

        long requiredStudyDays = StudyCalendar.countStudyDaysInclusive(requiredStartDate, requiredEndDate, offDays != null ? offDays : DEFAULT_OFF_DAYS);

        BigDecimal requiredPace = requiredStudyDays > 0L
                ? BigDecimal.valueOf(pendingTasks)
                .divide(BigDecimal.valueOf(requiredStudyDays), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        return new MetricsTaskPaceResponse.RequiredPace(
                pendingTasks,
                requiredStudyDays,
                requiredPace,
                requiredStartDate,
                requiredEndDate
        );
    }
}
