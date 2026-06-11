package com.gulshan17.deployment_tracker.service;

import com.gulshan17.deployment_tracker.dao.DeploymentDAO;
import com.gulshan17.deployment_tracker.entity.Deployment;
import com.gulshan17.deployment_tracker.entity.DeploymentMetrics;
import com.gulshan17.deployment_tracker.exception.DeploymentNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeploymentServiceTest {

    @Mock
    private DeploymentDAO deploymentDAO;

    @InjectMocks
    private DeploymentService deploymentService;

    @Test
    void shouldReturnDeploymentWhenFound() {

        Deployment deployment =
                new Deployment(
                        "deploy_1",
                        "billing-api",
                        "SUCCESS",
                        120,
                        Instant.now(),
                        "abc123");

        when(deploymentDAO.findById("deploy_1"))
                .thenReturn(deployment);

        Deployment result =
                deploymentService.findById("deploy_1");

        assertEquals("deploy_1", result.getId());
    }

    @Test
    void shouldThrowExceptionWhenDeploymentNotFound() {

        when(deploymentDAO.findById("deploy_999"))
                .thenReturn(null);

        assertThrows(
                DeploymentNotFoundException.class,
                () -> deploymentService.findById("deploy_999")
        );
    }

    @Test
    void shouldReturnZeroMetricsWhenNoDeployments() {

        when(deploymentDAO.findAll())
                .thenReturn(List.of());

        DeploymentMetrics metrics =
                assertDoesNotThrow(
                        () -> deploymentService.getMetrics());

        assertEquals(0, metrics.getTotalDeployments());
        assertEquals(0.0, metrics.getSuccessRate());
        assertEquals(0.0, metrics.getAverageDuration());
        assertEquals(0, metrics.getP95Duration());
    }

    @Test
    void shouldComputeMetricsForKnownData() {

        List<Deployment> deployments = List.of(
                new Deployment(
                        "deploy_1",
                        "billing-api",
                        "SUCCESS",
                        100,
                        Instant.now(),
                        "abc123"),
                new Deployment(
                        "deploy_2",
                        "billing-api",
                        "SUCCESS",
                        200,
                        Instant.now(),
                        "abc124"),
                new Deployment(
                        "deploy_3",
                        "billing-api",
                        "FAILED",
                        300,
                        Instant.now(),
                        "abc125"),
                new Deployment(
                        "deploy_4",
                        "billing-api",
                        "SUCCESS",
                        400,
                        Instant.now(),
                        "abc126"));

        when(deploymentDAO.findAll())
                .thenReturn(deployments);

        DeploymentMetrics metrics =
                deploymentService.getMetrics();

        assertEquals(4, metrics.getTotalDeployments());
        assertEquals(75.0, metrics.getSuccessRate());
        assertEquals(250.0, metrics.getAverageDuration());
        assertEquals(400, metrics.getP95Duration());
    }
}
