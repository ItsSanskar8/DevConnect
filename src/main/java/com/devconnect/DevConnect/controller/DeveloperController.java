package com.devconnect.DevConnect.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;

@RestController
@RequestMapping("/api/v1/developer")
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    @GetMapping("/")
    public List<Developer> getDevelopers() {
        return developerService.getAllDevelopers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Developer> getDeveloperByID(@PathVariable Long id) {
        Developer developer = developerService.getDeveloperByID(id);

        if (developer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(developer);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Developer>> getDevelopersBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int count) {
        return ResponseEntity.ok(developerService.getDevelopersBySkill(skill));
    }

    @PostMapping
    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
        Developer newDev = developerService.addDeveloper(developer);
        if (newDev == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(newDev);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {
        Developer newDev = developerService.replaceDeveloper(id, developer);

        if (newDev == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(newDev);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Developer> updateDeveloper(@PathVariable Long developerId,
            Map<String, Object> updatedValues) {
        return ResponseEntity.ok(developerService.updateDeveloper(developerId, updatedValues));
    }
}
