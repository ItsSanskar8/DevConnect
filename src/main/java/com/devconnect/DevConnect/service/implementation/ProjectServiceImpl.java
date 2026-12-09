package com.devconnect.DevConnect.service.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectStatus;
import com.devconnect.DevConnect.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final Map<Long, Project> projects = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Project> getAllProjects() {
        return new ArrayList<>(projects.values());
    }

    @Override
    public Project getProjectByID(Long projectId) {
        if (!projects.containsKey(projectId)) {
            return null;
        }

        return projects.get(projectId);
    }

    @Override
    public List<Project> getProjectsByTech(String tech) {
        return new ArrayList<>();
    }

    @Override
    public Project addProject(Project newProject) {
        for (Project existingProject : projects.values()) {
            boolean titleMatch = newProject.getTitle() != null &&
                    newProject.getTitle().equals(existingProject.getTitle());

            if (titleMatch) {
                return null;
            }
        }

        newProject.setProjectId(idCounter.getAndIncrement());
        projects.put(newProject.getProjectId(), newProject);
        return newProject;
    }

    @Override
    public Project replaceProject(Long projectId, Project newProject) {
        if (!projects.containsKey(projectId)) {
            return null;
        }

        newProject.setProjectId(projectId);
        projects.put(projectId, newProject);

        return newProject;
    }

    @Override
    public Project updateProject(Long projectId, Map<String, Object> updatedValues) {
        if (!projects.containsKey(projectId)) {
            return null;
        }

        Project project = projects.get(projectId);

        for (Map.Entry<String, Object> entry : updatedValues.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            switch (key) {
                case "title":
                    project.setTitle((String) value);
                    break;
                case "description":
                    project.setDescription((String) value);
                    break;
                case "status":
                    if (value instanceof ProjectStatus status) {
                        project.setStatus(status);
                    } else if (value instanceof String statusStr) {
                        project.setStatus(ProjectStatus.valueOf(statusStr.toUpperCase()));
                    }
                    break;
            }
        }

        return project;
    }
}
