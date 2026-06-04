package com.gulshan17.deployment_tracker.entity;

public class DeploymentMetrics {

    private final long totalDeployments;
    private final double successRate;
    private final double averageDuration;
    private final int p95Duration;

    public DeploymentMetrics(
            long totalDeployments,
            double successRate,
            double averageDuration,
            int p95Duration) {

        this.totalDeployments = totalDeployments;
        this.successRate = successRate;
        this.averageDuration = averageDuration;
        this.p95Duration = p95Duration;
    }

    public long getTotalDeployments() {
        return totalDeployments;
    }

    public double getSuccessRate() {
        return successRate;
    }

    public double getAverageDuration() {
        return averageDuration;
    }

    public int getP95Duration() {
        return p95Duration;
    }
}