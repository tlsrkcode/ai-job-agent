package com.tlsrkworks.jobagent.dto;

import lombok.Data;

import java.util.List;
@Data
public class JobRequest {

    private String email;
    private List<String> skills;
    private List<String> roles;
    private List<String> location;
    private String experience;
    private String education;
    private List<String> keywords;

    private int page = 0;   // default page
    private int size = 10;  // default size

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }

    public List<String> getLocation() { return location; }
    public void setLocation(List<String> location) { this.location = location; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public List<String> getKeywords() { return keywords; }
    public void setKeywords(List<String> keywords) { this.keywords = keywords; }
}