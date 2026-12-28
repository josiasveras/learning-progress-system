package com.app.lps.weeklytasktarget;

import com.app.lps.goal.Goal;
import com.app.lps.goal.GoalRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class WeeklyTaskTargetService {

    private final WeeklyTaskTargetRepository weeklyTaskTargetRepository;
    private final GoalRepository goalRepository;

    public WeeklyTaskTargetService(WeeklyTaskTargetRepository weeklyTaskTargetRepository, GoalRepository goalRepository) {
        this.weeklyTaskTargetRepository = weeklyTaskTargetRepository;
        this.goalRepository = goalRepository;
    }

    @Transactional
    public WeeklyTaskTarget upsertWeeklyTaskTarget(Long goalId, LocalDate referenceDate, int targetTasks) {
        if (targetTasks <= 0) {
            throw new IllegalArgumentException("Target tasks must be greater than zero.");
        }

        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new EntityNotFoundException("Goal not found with id: " + goalId));

        LocalDate weekStartDate = WeeklyWindow.normalizeToStartOfWeek(referenceDate);

        return weeklyTaskTargetRepository.findByGoal_IdAndWeekStartDate(goalId, weekStartDate)
                .map(existing -> {
                    existing.setTargetTasks(targetTasks);
                    return existing;
                })
                .orElseGet(() -> {
                    WeeklyTaskTarget created = new WeeklyTaskTarget(goal, weekStartDate, targetTasks);
                    return weeklyTaskTargetRepository.save(created);
                });
    }
}
