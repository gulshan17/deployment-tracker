package com.gulshan17.deployment_tracker.service;

import com.gulshan17.deployment_tracker.dao.DeploymentDAO;
import com.gulshan17.deployment_tracker.entity.Deployment;
import com.gulshan17.deployment_tracker.entity.DeploymentMetrics;
import com.gulshan17.deployment_tracker.exception.DeploymentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeploymentService {
    private final DeploymentDAO deploymentDAO;

    @Autowired
    public DeploymentService(DeploymentDAO deploymentDAO) {
        this.deploymentDAO = deploymentDAO;
    }

    public List<Deployment> findAll() {
        return deploymentDAO.findAll();
    }

    public Deployment findById(String id) {
        Deployment deployment = deploymentDAO.findById(id);
        if (deployment == null) {
            throw new DeploymentNotFoundException(
                    "Deployment not found: " + id);
        }
        return deployment;
    }

    public List<Deployment> findByService(String service) {
        return deploymentDAO.findByService(service);
    }

    public List<Deployment> findByStatus(String status) {
        return deploymentDAO.findByStatus(status);
    }

    public List<Deployment> findByServiceAndStatus(
            String service,
            String status) {

        return deploymentDAO.findByServiceAndStatus(
                service,
                status);
    }

    public DeploymentMetrics getMetrics() {

        List<Deployment> deployments =
                deploymentDAO.findAll();

        if (deployments.isEmpty()) {
            return new DeploymentMetrics(0, 0.0, 0.0, 0);
        }

        long totalDeployments =
                deployments.size();

        long successfulDeployments =
                deployments.stream()
                        .filter(d ->
                                "SUCCESS".equals(d.getStatus()))
                        .count();

        double successRate =
                (double) successfulDeployments
                        / totalDeployments * 100;

        double averageDuration =
                deployments.stream()
                        .mapToInt(Deployment::getDuration)
                        .average()
                        .orElse(0);

        List<Integer> durations =
                deployments.stream()
                        .map(Deployment::getDuration)
                        .sorted()
                        .toList();

        int p95Index =
                (int) Math.ceil(
                        durations.size() * 0.95) - 1;

        int p95Duration =
                durations.get(p95Index);

        return new DeploymentMetrics(
                totalDeployments,
                successRate,
                averageDuration,
                p95Duration
        );
    }
}
