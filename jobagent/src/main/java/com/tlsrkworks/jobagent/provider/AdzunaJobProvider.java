package com.tlsrkworks.jobagent.provider;

import com.tlsrkworks.jobagent.dto.AdzunaJob;
import com.tlsrkworks.jobagent.dto.AdzunaResponse;
import com.tlsrkworks.jobagent.dto.JobRequest;
import com.tlsrkworks.jobagent.dto.JobResult;
import com.tlsrkworks.jobagent.mapper.AdzunaJobMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdzunaJobProvider implements JobProvider {

    @Value("${adzuna.app_id}")
    private String appId;

    @Value("${adzuna.app_key}")
    private String appKey;

    @Value("${adzuna.country}")
    private String country;

    private final RestTemplate restTemplate;
    private final AdzunaJobMapper mapper;

    // ✅ Constructor Injection (BEST PRACTICE)
    public AdzunaJobProvider(RestTemplate restTemplate, AdzunaJobMapper mapper) {
        this.restTemplate = restTemplate;
        this.mapper = mapper;
    }

    @Override
    public List<JobResult> fetchJobs(JobRequest request) {

        List<JobResult> allJobs = new ArrayList<>();

        try {
            String keyword = String.join(" ", request.getSkills());
            String location = String.join(" ", request.getLocation());

            String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
            String encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);

            int pagesToFetch = 3; // 🔥 fetch 3 pages (~50-75 jobs)

            for (int page = 1; page <= pagesToFetch; page++) {

                String url = String.format(
                        "https://api.adzuna.com/v1/api/jobs/%s/search/%d?app_id=%s&app_key=%s&what=%s&where=%s",
                        country, page, appId, appKey, encodedKeyword, encodedLocation
                );

                AdzunaResponse response =
                        restTemplate.getForObject(url, AdzunaResponse.class);

                if (response == null || response.getResults() == null) break;

                List<JobResult> jobs = mapper.toJobResults(response.getResults());

                jobs.forEach(job ->
                        job.setMatchReason("Matched based on your skills: " + keyword)
                );

                allJobs.addAll(jobs);
            }

        } catch (Exception e) {
            System.out.println("❌ Adzuna API error: " + e.getMessage());
        }

        return allJobs;
    }
}