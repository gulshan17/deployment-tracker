package com.gulshan17.deployment_tracker.controller;

import com.gulshan17.deployment_tracker.entity.Deployment;
import com.gulshan17.deployment_tracker.exception.DeploymentNotFoundException;
import com.gulshan17.deployment_tracker.service.DeploymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DeploymentController.class)
class DeploymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DeploymentService deploymentService;

    @Test
    void shouldReturnDeployment() throws Exception {

        Deployment deployment =
                new Deployment(
                        "deploy_1",
                        "billing-api",
                        "SUCCESS",
                        120,
                        Instant.now(),
                        "abc123");

        when(deploymentService.findById("deploy_1"))
                .thenReturn(deployment);

        mockMvc.perform(
                        get("/deployments/deploy_1"))
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$.id")
                                .value("deploy_1"));
    }

    @Test
    void shouldReturnJsonApiErrorWhenDeploymentNotFound() throws Exception {

        when(deploymentService.findById("deploy_999"))
                .thenThrow(new DeploymentNotFoundException(
                        "Deployment not found: deploy_999"));

        mockMvc.perform(
                        get("/deployments/deploy_999"))
                .andExpect(status().isNotFound())
                .andExpect(
                        jsonPath("$.status")
                                .value(404))
                .andExpect(
                        jsonPath("$.message")
                                .value("Deployment not found: deploy_999"));
    }
}
