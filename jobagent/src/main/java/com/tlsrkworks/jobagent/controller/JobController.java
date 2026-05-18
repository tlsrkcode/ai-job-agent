package com.tlsrkworks.jobagent.controller;

import com.tlsrkworks.jobagent.dto.JobRequest;
import com.tlsrkworks.jobagent.dto.JobResponse;
import com.tlsrkworks.jobagent.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/job")
@CrossOrigin("*")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/apply")
    public JobResponse getJobs(@RequestBody JobRequest request) {
        return jobService.getJobs(request);
    }
}