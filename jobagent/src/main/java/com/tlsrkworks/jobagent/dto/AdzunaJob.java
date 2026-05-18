package com.tlsrkworks.jobagent.dto;

public class AdzunaJob {

    private String title;
    private String description;
    private Double salaryMin;
    private Double salaryMax;
    private String redirectUrl;
    private Company company;

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Double getSalaryMin() { return salaryMin; }
    public Double getSalaryMax() { return salaryMax; }
    public String getRedirectUrl() { return redirectUrl; }
    public Company getCompany() { return company; }
}