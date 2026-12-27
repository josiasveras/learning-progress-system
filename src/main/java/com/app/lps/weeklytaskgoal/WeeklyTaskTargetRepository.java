package com.app.lps.weeklytaskgoal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface WeeklyTaskTargetRepository extends JpaRepository<WeeklyTaskTarget, Long> {

    Optional<WeeklyTaskTarget> findByGoal_IdAndWeekStartDate(Long goalId, LocalDate weekStartDate);

    Optional<WeeklyTaskTarget> findTopByGoal_IdAndWeekStartDateLessThanOrderByWeekStartDateDesc(Long goalId, LocalDate weekStartDate);
}
