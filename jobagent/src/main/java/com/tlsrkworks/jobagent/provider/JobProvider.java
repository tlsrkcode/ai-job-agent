package com.tlsrkworks.jobagent.provider;

import com.tlsrkworks.jobagent.dto.JobRequest;
import com.tlsrkworks.jobagent.dto.JobResponse;
import com.tlsrkworks.jobagent.dto.JobResult;

import java.util.List;

public interface JobProvider {
    List<JobResult> fetchJobs(JobRequest request);
}