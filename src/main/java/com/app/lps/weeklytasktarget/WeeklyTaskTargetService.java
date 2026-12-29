package com.app.lps.weeklytasktarget;

import com.app.lps.enums.TargetSource;
import com.app.lps.goal.Goal;
import com.app.lps.goal.GoalRepository;
import com.app.lps.task.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;

@Service
public class WeeklyTaskTargetService {

    private final WeeklyTaskTargetRepository weeklyTaskTargetRepository;
    private final GoalRepository goalRepository;
    private final TaskRepository taskRepository;

    public WeeklyTaskTargetService(WeeklyTaskTargetRepository weeklyTaskTargetRepository, GoalRepository goalRepository, TaskRepository taskRepository) {
        this.weeklyTaskTargetRepository = weeklyTaskTargetRepository;
        this.goalRepository = goalRepository;
        this.taskRepository = taskRepository;
    }

    private WeeklyTaskTargetResponse toWeeklyTaskTargetResponse(WeeklyTaskTarget weeklyTaskTarget) {
        return new WeeklyTaskTargetResponse(
                weeklyTaskTarget.getId(),
                weeklyTaskTarget.getGoal().getId(),
                weeklyTaskTarget.getWeekStartDate(),
                weeklyTaskTarget.getTargetTasks(),
                weeklyTaskTarget.getCreatedAt(),
                weeklyTaskTarget.getUpdatedAt()
        );
    }

    @Transactional
    public WeeklyTaskTargetResponse upsertWeeklyTaskTarget(Long goalId, WeeklyTaskTargetRequest weeklyTaskTargetRequest) {
        int targetTasks = weeklyTaskTargetRequest.targetTasks();
        LocalDate referenceDate = weeklyTaskTargetRequest.weekStartDate();

        if (targetTasks <= 0) {
            throw new IllegalArgumentException("Target tasks must be greater than zero.");
        }

        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Goal with ID " + goalId + " not found."));

        LocalDate weekStartDate = WeeklyWindow.normalizeToStartOfWeek(referenceDate);

        return weeklyTaskTargetRepository.findByGoal_IdAndWeekStartDate(goalId, weekStartDate)
                .map(existing -> {
                    existing.setTargetTasks(targetTasks);
                    return toWeeklyTaskTargetResponse(existing);
                })
                .orElseGet(() -> {
                    WeeklyTaskTarget created = new WeeklyTaskTarget(goal, weekStartDate, targetTasks);
                    weeklyTaskTargetRepository.save(created);
                    return toWeeklyTaskTargetResponse(created);
                });
    }

    public WeeklyTaskTargetResponse getWeeklyTaskTargetByGoalIdAndWeekStartDate(Long goalId, LocalDate weekStartDate) {
        goalRepository.findById(goalId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Goal with ID " + goalId + " not found."));

        if (weekStartDate == null) {
            weekStartDate = LocalDate.now();
        }

        LocalDate normalizedWeekStartDate = WeeklyWindow.normalizeToStartOfWeek(weekStartDate);

        return weeklyTaskTargetRepository.findByGoal_IdAndWeekStartDate(goalId, normalizedWeekStartDate)
                .map(this::toWeeklyTaskTargetResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "WeeklyTaskTarget with weekStartDate " + normalizedWeekStartDate + " not found."));
    }

    public record WeeklyProgressSummary(
            LocalDate weekStartDate,
            int weekNumber,
            int weekYear,
            Integer targetTasks,
            long completedTasks,
            Long marginTasks,
            TargetSource source
    ) { }

    @Transactional(readOnly = true)
    public WeeklyProgressSummary getWeeklyProgress(Long goalId, LocalDate referenceDate) {
        if (!goalRepository.existsById(goalId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Goal with ID " + goalId + " not found.");
        }

        LocalDate weekStartDate = WeeklyWindow.normalizeToStartOfWeek(referenceDate);
        LocalDate exclusiveEndDate = weekStartDate.plusWeeks(1);

        ResolvedTarget resolved = resolveTarget(goalId, weekStartDate);

        long completedTasks = taskRepository.findCompletedWeeklyTaskTarget(
                goalId,
                weekStartDate,
                exclusiveEndDate
        );

        Integer targetTasks = resolved.target() != null
                ? resolved.target().getTargetTasks()
                : null;

        Long marginTasks = targetTasks != null
                ? targetTasks - completedTasks
                : null;

        return new WeeklyProgressSummary(
                weekStartDate,
                weekStartDate.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR),
                weekStartDate.get(IsoFields.WEEK_BASED_YEAR),
                targetTasks,
                completedTasks,
                marginTasks,
                resolved.source()
        );
    }

    private ResolvedTarget resolveTarget(Long goalId, LocalDate weekStartDate) {
        return weeklyTaskTargetRepository
                .findByGoal_IdAndWeekStartDate(goalId, weekStartDate)
                .map(ResolvedTarget::exact)
                .orElseGet(() -> weeklyTaskTargetRepository
                        .findTopByGoal_IdAndWeekStartDateLessThanOrderByWeekStartDateDesc(goalId, weekStartDate)
                        .map(ResolvedTarget::fallback)
                        .orElseGet(ResolvedTarget::defaultEmpty));
    }

    private LocalDate normalizeToStartOfWeek(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Reference date cannot be null.");
        }
        return date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }

    private record ResolvedTarget(
            WeeklyTaskTarget target,
            TargetSource source
    ) {
        static ResolvedTarget exact(WeeklyTaskTarget target) {
            return new ResolvedTarget(target, TargetSource.GOAL_WEEKLY_TARGET);
        }

        static ResolvedTarget fallback(WeeklyTaskTarget target) {
            return new ResolvedTarget(target, TargetSource.FALLBACK);
        }

        static ResolvedTarget defaultEmpty() {
            return new ResolvedTarget(null, TargetSource.DEFAULT);
        }
    }
}
