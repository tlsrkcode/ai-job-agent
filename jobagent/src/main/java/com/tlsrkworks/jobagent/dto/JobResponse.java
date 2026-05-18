package com.tlsrkworks.jobagent.dto;

import lombok.Data;

import java.util.List;

@Data
public class JobResponse {

    private String message;
    private List<JobResult> jobs;

    private int total;
    private int page;
    private int size;

    public JobResponse(String message, List<JobResult> jobs,
                       int total, int page, int size) {
        this.message = message;
        this.jobs = jobs;
        this.total = total;
        this.page = page;
        this.size = size;
    }

    public JobResponse(List<JobResult> jobs, int size) {
        this.jobs = jobs;
        this.size = size;
    }

    // ✅ Getters
    public String getMessage() {
        return message;
    }

    public List<JobResult> getJobs() {
        return jobs;
    }

    // ✅ Setters (optional)
    public void setMessage(String message) {
        this.message = message;
    }

    public void setJobs(List<JobResult> jobs) {
        this.jobs = jobs;
    }
}