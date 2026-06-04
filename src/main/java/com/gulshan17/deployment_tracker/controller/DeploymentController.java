package com.gulshan17.deployment_tracker.controller;

import com.gulshan17.deployment_tracker.entity.Deployment;
import com.gulshan17.deployment_tracker.entity.DeploymentMetrics;
import com.gulshan17.deployment_tracker.service.DeploymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deployments")
public class DeploymentController {
    private final DeploymentService deploymentService;

    @Autowired
    public DeploymentController(DeploymentService deploymentService) {
        this.deploymentService = deploymentService;
    }

    @GetMapping
    public List<Deployment> getDeployments(
            @RequestParam(required = false) String service,
            @RequestParam(required = false) String status) {

        if (service != null && status != null) {
            return deploymentService.findByServiceAndStatus(
                    service,
                    status);
        }

        if (service != null) {
            return deploymentService.findByService(service);
        }

        if (status != null) {
            return deploymentService.findByStatus(status);
        }

        return deploymentService.findAll();
    }

    @GetMapping("/{id}")
    public Deployment getDeployment(@PathVariable String id) {
        return deploymentService.findById(id);
    }

    @GetMapping("/metrics")
    public DeploymentMetrics getMetrics() {
        return deploymentService.getMetrics();
    }

}
