package com.gulshan17.deployment_tracker.exception;

import java.time.Instant;

public record ApiError(int status, String error, String message, Instant timestamp) {}
