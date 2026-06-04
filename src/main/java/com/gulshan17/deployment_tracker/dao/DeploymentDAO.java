package com.gulshan17.deployment_tracker.dao;

import com.gulshan17.deployment_tracker.entity.Deployment;

import java.util.List;

public interface DeploymentDAO {

    List<Deployment> findAll();

    Deployment findById(String id);

    List<Deployment> findByService(String service);

    List<Deployment> findByStatus(String status);

    List<Deployment> findByServiceAndStatus(
            String service,
            String status
    );
}

