package com.tlsrkworks.jobagent.model;

import java.util.List;

public class UserProfile {

    private List<String> skills;

    private Integer experience;

    private String location;

    private String preferredRole;

    public UserProfile() {
    }

    public UserProfile(List<String> skills,
                       Integer experience,
                       String location,
                       String preferredRole) {
        this.skills = skills;
        this.experience = experience;
        this.location = location;
        this.preferredRole = preferredRole;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPreferredRole() {
        return preferredRole;
    }

    public void setPreferredRole(String preferredRole) {
        this.preferredRole = preferredRole;
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "skills=" + skills +
                ", experience=" + experience +
                ", location='" + location + '\'' +
                ", preferredRole='" + preferredRole + '\'' +
                '}';
    }
}