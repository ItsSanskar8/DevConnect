package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private Long id;
    private String title;
    private String description;
    private List<String> techStack;
    private String repoUrl;
    private String liveUrl;
    private String status;
    private Long ownerId;
    private LocalDateTime createdAt;

    public Project() {
        createdAt = LocalDateTime.now();
    }

    public Project(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.techStack = new ArrayList<>();
        createdAt = LocalDateTime.now();
    }

    public Project(Long id, String title, String description, Long ownerId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.ownerId = ownerId;
        this.techStack = new ArrayList<>();
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public void setTechStack(List<String> techStack) {
        if (this.techStack == null) {
            this.techStack = new ArrayList<>();
        } else {
            this.techStack.clear();
        }
        if (techStack != null) {
            this.techStack.addAll(techStack);
        }
    }

    public void addTech(String tech) {
        if (this.techStack == null) {
            this.techStack = new ArrayList<>();
        }
        this.techStack.add(tech);
    }

    public void addTechStack(List<String> techStack) {
        if (techStack == null) {
            return;
        }
        if (this.techStack == null) {
            this.techStack = new ArrayList<>();
        }
        this.techStack.addAll(techStack);
    }

    public String getRepoUrl() {
        return repoUrl;
    }

    public void setRepoUrl(String repoUrl) {
        this.repoUrl = repoUrl;
    }

    public String getLiveUrl() {
        return liveUrl;
    }

    public void setLiveUrl(String liveUrl) {
        this.liveUrl = liveUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
