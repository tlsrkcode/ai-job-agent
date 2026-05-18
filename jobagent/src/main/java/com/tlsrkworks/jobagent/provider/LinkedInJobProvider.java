package com.tlsrkworks.jobagent.provider;

import com.tlsrkworks.jobagent.dto.JobRequest;
import com.tlsrkworks.jobagent.dto.JobResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LinkedInJobProvider implements JobProvider {

    @Override
    public List<JobResult> fetchJobs(JobRequest request) {

        String keyword = String.join(" ", request.getSkills());
        String location = String.join(" ", request.getLocation());

        String url = "https://www.linkedin.com/jobs/search/?keywords="
                + keyword.replace(" ", "%20")
                + "&location="
                + location.replace(" ", "%20");

        JobResult job = new JobResult();

        job.setCompanyName("LinkedIn");  // source placeholder
        job.setRole("View jobs for: " + keyword);
        job.setExperience("Varies");
        job.setSalary("Not disclosed");
        job.setDescription("Redirects to LinkedIn job search results for your profile");
        job.setApplyLink(url);
        job.setSource("LinkedIn");
        job.setMatchReason("Jobs curated based on your skills: " + keyword);

        return List.of(job);
    }
}