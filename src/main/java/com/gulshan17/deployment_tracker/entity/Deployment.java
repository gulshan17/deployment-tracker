package com.gulshan17.deployment_tracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


import java.time.Instant;

@Entity
@Table(name = "deployment")
public class Deployment {

    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "service")
    private String service;

    @Column(name = "status")
    private String status;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "timestamp")
    private Instant timestamp;

    @Column(name = "commit_sha")
    private String commitSha;

    // constructors, getters, setters

    public Deployment() {}

    public Deployment(String id, String service, String status, Integer duration, Instant timestamp, String commitSha) {
        this.id = id;
        this.service = service;
        this.status = status;
        this.duration = duration;
        this.timestamp = timestamp;
        this.commitSha = commitSha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getCommitSha() {
        return commitSha;
    }

    public void setCommitSha(String commitSha) {
        this.commitSha = commitSha;
    }

    @Override
    public String toString() {
        return "Deployment{" +
                "id='" + id + '\'' +
                ", service='" + service + '\'' +
                ", status='" + status + '\'' +
                ", duration=" + duration +
                ", timestamp=" + timestamp +
                ", commitSha='" + commitSha + '\'' +
                '}';
    }
}
