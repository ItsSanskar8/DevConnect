package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

/**
 * Developer is a JPA entity mapped to the "developers" table.
 * Hibernate will create/manage this table based on our annotations.
 */
@Entity
@Table(name = "developers")
public class Developer {

    // @EmbeddedId
    // private DeveloperId developerId;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "developerId")
    private Long developerId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "phoneNumber", nullable = false, unique = true)
    private String phoneNumber;

    @Column(name = "bio", nullable = false, length = 1000)
    private String bio;

    @Column(name = "linkedInURL", unique = true)
    private String linkedInURL;

    @Column(name = "githubURL", unique = true)
    private String githubInURL;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "skills", joinColumns = @JoinColumn(name = "developerId"))
    private List<String> skills;
    private String city;
    private Double yearsOfExperience;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Developer() { // Required by JPA — must have no-arg constructor
    }

    public Developer(Long id, String name, String email) {
        this.developerId = id;
        this.name = name;
        this.email = email;
        this.skills = new ArrayList<>();
        createdAt = LocalDateTime.now();
    }

    public Developer(Long id, String name, String email, String phoneNumber) {
        this.developerId = id;
        this.name = name;
        this.email = email;
        this.skills = new ArrayList<>();
        this.phoneNumber = phoneNumber;
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return developerId;
    }

    public void setId(long id2) {
        this.developerId = id2;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }

        this.skills.addAll(skills);

    }

    public void addSkill(String skill) {
        if (skills == null) {
            skills = new ArrayList<>();
        }
        this.skills.add(skill);
    }

    public void addSkills(List<String> skills) {
        if (skills == null) {
            this.skills = skills;
        } else {
            this.skills.addAll(skills);
        }
    }

    public String getLinkedInURL() {
        return linkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        this.linkedInURL = linkedInURL;
    }

    public String getGithubInURL() {
        return githubInURL;
    }

    public void setGithubInURL(String githubInURL) {
        this.githubInURL = githubInURL;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}