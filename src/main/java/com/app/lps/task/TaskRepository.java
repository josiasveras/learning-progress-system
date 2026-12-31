package com.app.lps.task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    @Query(
            value = """
                    SELECT
                        COUNT(CASE WHEN task_status = 'COMPLETED' THEN 1 END) AS completedTasks,
                        COUNT(*) AS totalTasks
                    FROM tasks
                    WHERE goal_id = :goalId
                    """,
            nativeQuery = true
    )
    TaskProgressProjection findProgressByGoalId(@Param("goalId") Long goalId);

    @Query(
            value = """
                    SELECT
                        COUNT(*) AS completedTasks,
                        MIN(task_start_date) AS firstCompletedStartDate,
                        MAX(task_completed_date) AS lastCompletedDate
                    FROM tasks
                    WHERE goal_id = :goalId
                        AND task_status = 'COMPLETED'
                    """,
            nativeQuery = true
    )
    TaskPaceProjection findActualPaceMetricsByGoalId(@Param("goalId") Long goalId);

    @Query(
            value = """
                    SELECT
                        COUNT(t.task_id) AS pendingTasks,
                        MIN(t.task_start_date) AS firstPendingTaskStartDate,
                        g.goal_target_date AS goalTargetEndDate
                    FROM goals g
                    LEFT JOIN tasks t
                        ON t.goal_id = g.goal_id
                       AND t.task_status NOT IN ('COMPLETED', 'CANCELLED')
                    WHERE g.goal_id = :goalId
                    GROUP BY g.goal_id, g.goal_target_date
                    """,
            nativeQuery = true
    )
    TaskPaceProjection findRequiredPaceMetricsByGoalId(@Param("goalId") Long goalId);

    @Query(
            value = """
                    SELECT COUNT(task_completed_date) AS CompletedWeeklyTaskTarget
                    FROM tasks
                    WHERE goal_id = :goalId
                      AND task_status = 'COMPLETED'
                      AND task_completed_date >= :inclusiveStartDate
                      AND task_completed_date < :exclusiveEndDate
                    """,
            nativeQuery = true
    )
    Long findCompletedWeeklyTaskTarget(@Param("goalId") Long goalId, @Param("inclusiveStartDate") LocalDate inclusiveStartDate, @Param("exclusiveEndDate") LocalDate exclusiveEndDate);
}