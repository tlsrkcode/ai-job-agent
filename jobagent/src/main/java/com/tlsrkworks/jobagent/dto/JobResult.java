package com.tlsrkworks.jobagent.dto;

import java.time.LocalDate;

public class JobResult {

    private String companyName;
    private String role;
    private String experience;
    private String salary;
    private String description;
    private String applyLink;
    private String source;        // Adzuna / LinkedIn / future sources
    private String matchReason;
    private int matchScore;
    private LocalDate postedDate;
    // why this job matched


    public JobResult(String companyName, String role, String experience, String salary, String description, String applyLink, String source, String matchReason, int matchScore, LocalDate postedDate) {
        this.companyName = companyName;
        this.role = role;
        this.experience = experience;
        this.salary = salary;
        this.description = description;
        this.applyLink = applyLink;
        this.source = source;
        this.matchReason = matchReason;
        this.matchScore = matchScore;
        this.postedDate = postedDate;
    }

    public LocalDate getPostedDate() {
        return postedDate;
    }

    public void setPostedDate(LocalDate postedDate) {
        this.postedDate = postedDate;
    }

    public JobResult(){}
    // 🔧 Constructor
    public JobResult(String companyName,
                     String role,
                     String experience,
                     String salary,
                     String description,
                     String applyLink,
                     String source,
                     String matchReason,
                     int matchScore) {

        this.companyName = companyName;
        this.role = role;
        this.experience = experience;
        this.salary = salary;
        this.description = description;
        this.applyLink = applyLink;
        this.source = source;
        this.matchReason = matchReason;
        this.matchScore = matchScore;
    }

    // ✅ Getters

    public String getCompanyName() {
        return companyName;
    }

    public String getRole() {
        return role;
    }

    public String getExperience() {
        return experience;
    }

    public String getSalary() {
        return salary;
    }

    public String getDescription() {
        return description;
    }

    public String getApplyLink() {
        return applyLink;
    }

    public String getSource() {
        return source;
    }

    public String getMatchReason() {
        return matchReason;
    }

    public int getMatchScore() {
        return matchScore;
    }



    // ✅ Setters (optional but useful)

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setApplyLink(String applyLink) {
        this.applyLink = applyLink;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setMatchReason(String matchReason) {
        this.matchReason = matchReason;
    }

    public void setMatchScore(int matchScore) {
        this.matchScore = matchScore;
    }
}