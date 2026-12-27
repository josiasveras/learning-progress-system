package com.app.lps.weeklytaskgoal;

import com.app.lps.goal.Goal;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "weekly_task_goals")
public class WeeklyTaskGoal {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "goal_id", nullable = false)
    private Goal goal;

    @Column(name = "week_start_date ", nullable = false)
    private LocalDate weekStartDate;

    @Column(name = "target_tasks ", nullable = false)
    private Integer targetTasks;

    @Column(name = "week_number ", nullable = false)
    private Integer weekNumber;

    public WeeklyTaskGoal() {
    }

    public WeeklyTaskGoal(Long id, Goal goal, LocalDate weekStartDate, Integer targetTasks) {
        this.id = id;
        this.goal = goal;
        this.weekStartDate = weekStartDate;
        this.targetTasks = targetTasks;
    }

    public Long getId() {
        return id;
    }

    public Goal getGoal() {
        return goal;
    }

    public void setGoal(Goal goal) {
        this.goal = goal;
    }

    public LocalDate getWeekStartDate() {
        return weekStartDate;
    }

    public void setWeekStartDate(LocalDate weekStartDate) {
        this.weekStartDate = weekStartDate;
    }

    public Integer getTargetTasks() {
        return targetTasks;
    }

    public void setTargetTasks(Integer targetTasks) {
        this.targetTasks = targetTasks;
    }

    public Integer getWeekNumber() {
        return weekNumber;
    }

    public void setWeekNumber(Integer weekNumber) {
        this.weekNumber = weekNumber;
    }
}