package com.devconnect.DevConnect.service;

import java.util.List;
import java.util.Map;

import com.devconnect.DevConnect.model.Project;

public interface ProjectService {
    public List<Project> getAllProjects();

    public Project getProjectByID(Long projectId);

    public List<Project> getProjectsByTech(String tech);

    public Project addProject(Project newProject);

    public Project replaceProject(Long projectId, Project newProject);

    public Project updateProject(Long projectId, Map<String, Object> updatedValues);
}
