package com.app.lps.metrics;

public record MetricsTaskProgressResponse(
        Long goalId,
        long completedTasks,
        long totalTasks,
        double progressRatio,
        double progressPercent
) {
    public static MetricsTaskProgressResponse of(Long goalId, long completedTasks, long totalTasks) {
        if (totalTasks <= 0) {
            return new MetricsTaskProgressResponse(goalId, 0L, 0L, 0.0, 0.0);
        }
        double ratio = (double) completedTasks / totalTasks;
        double percent = Math.round(ratio * 10000.0) / 100.0;
        return new MetricsTaskProgressResponse(goalId, completedTasks, totalTasks, ratio, percent);
    }
}
