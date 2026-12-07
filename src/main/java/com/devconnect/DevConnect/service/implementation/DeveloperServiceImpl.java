package com.devconnect.DevConnect.service.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    private final Map<Long, Developer> developers = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developers.values());
    }

    @Override
    public Developer getDeveloperByID(Long developerId) {
        if (!developers.containsKey(developerId)) {
            return null;
        }

        return developers.get(developerId);
    }

    @Override
    public List<Developer> getDevelopersBySkill(String skill) {
        List<Developer> developersWithSkill = new ArrayList<>();

        for (Developer developer : developers.values()) {
            if (developer.getSkills() != null && developer.getSkills().contains(skill)) {
                developersWithSkill.add(developer);
            }
        }

        return developersWithSkill;
    }

    @Override
    public Developer addDeveloper(Developer newDeveloper) {
        for (Developer existingDeveloper : developers.values()) {
            boolean emailMatch = newDeveloper.getEmail() != null &&
                    newDeveloper.getEmail().equals(existingDeveloper.getEmail());
            boolean phoneMatch = newDeveloper.getPhoneNumber() != null &&
                    newDeveloper.getPhoneNumber().equals(existingDeveloper.getPhoneNumber());

            if (emailMatch || phoneMatch) {
                return null;
            }
        }

        newDeveloper.setId(idCounter.getAndIncrement());
        developers.put(newDeveloper.getId(), newDeveloper);
        return newDeveloper;
    }

    @Override
    public Developer replaceDeveloper(Long developerId, Developer newDeveloper) {
        if (!developers.containsKey(developerId)) {
            return null;
        }

        newDeveloper.setId(developerId);
        developers.put(developerId, newDeveloper);

        return newDeveloper;
    }

    @Override
    public Developer updateDeveloper(Long developerId, Map<String, Object> updatedValues) {
        if (!developers.containsKey(developerId)) {
            return null;
        }

        return null;
    }
}
