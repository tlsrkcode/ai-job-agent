package com.tlsrkworks.jobagent.provider;

import com.tlsrkworks.jobagent.dto.JobRequest;
import com.tlsrkworks.jobagent.dto.JobResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IndeedJobProvider implements JobProvider {

    @Override
    public List<JobResult> fetchJobs(JobRequest request) {

        String keyword = String.join(" ", request.getSkills());
        String location = String.join(" ", request.getLocation());

        String url = "https://www.indeed.com/jobs?q="
                + keyword.replace(" ", "+")
                + "&l="
                + location.replace(" ", "+");

        JobResult job = new JobResult();

        job.setCompanyName("Indeed");
        job.setRole("View jobs for: " + keyword);
        job.setExperience("Varies");
        job.setSalary("Not disclosed");
        job.setDescription("Redirects to Indeed job listings based on your preferences");
        job.setApplyLink(url);
        job.setSource("Indeed");
        job.setMatchReason("Jobs based on your search filters");

        return List.of(job);
    }
}