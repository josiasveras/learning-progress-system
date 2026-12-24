package com.app.lps.task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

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
}
