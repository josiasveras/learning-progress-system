package com.app.lps.weeklytaskgoal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface WeeklyTaskTargetRepository extends JpaRepository<WeeklyTaskTarget, Long> {

    Optional<WeeklyTaskTarget> findWeeklyTaskTargetByGoalIdAndWeekStartDate(Long goalId, LocalDate weekStartDate);
}
