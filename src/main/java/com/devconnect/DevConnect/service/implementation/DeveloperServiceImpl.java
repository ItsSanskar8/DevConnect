package com.devconnect.DevConnect.service.implementation;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {

        List<Developer> developers = developerRepository.findAll();

        return developers;
    }

    @Override
    public Developer getDeveloperByID(Long developerId) {
        try {
            Developer developer = developerRepository.getReferenceById(developerId);

            return developer;
        } catch (EntityNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Developer> getDevelopersBySkill(String skill) {
        List<Developer> developers = developerRepository.findDevelopersBySkill(skill);

        return developers;
    }

    @Override
    public Developer addDeveloper(Developer newDeveloper) {
        if (developerRepository.findByEmailOrPhoneNumber(newDeveloper.getEmail(),
                newDeveloper.getPhoneNumber()).isPresent()) {
            return null;
        }

        return developerRepository.save(newDeveloper);
    }

    @Override
    public Developer replaceDeveloper(Long developerId, Developer newDeveloper) {
        return null;
    }

    @Override
    public Developer updateDeveloper(Long developerId, Map<String, Object> updatedValues) {
        return null;
    }
}
