package com.gulshan17.deployment_tracker.exception;

public class DeploymentNotFoundException extends RuntimeException {

    public DeploymentNotFoundException(String message) {
        super(message);
    }
}