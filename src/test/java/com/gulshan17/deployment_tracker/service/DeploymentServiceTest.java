package com.gulshan17.deployment_tracker.service;

import com.gulshan17.deployment_tracker.dao.DeploymentDAO;
import com.gulshan17.deployment_tracker.entity.Deployment;
import com.gulshan17.deployment_tracker.exception.DeploymentNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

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
}
