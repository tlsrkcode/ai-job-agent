package com.tlsrkworks.jobagent.provider;

import com.tlsrkworks.jobagent.dto.JobRequest;
import com.tlsrkworks.jobagent.dto.JobResult;
import com.tlsrkworks.jobagent.dto.JSearchJob;
import com.tlsrkworks.jobagent.dto.JSearchResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class JSearchJobProvider implements JobProvider {

    @Value("${rapidapi.key}")
    private String apiKey;

    @Value("${rapidapi.host}")
    private String apiHost;

    private final RestTemplate restTemplate;

    public JSearchJobProvider(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<JobResult> fetchJobs(JobRequest request) {

        List<JobResult> jobs = new ArrayList<>();

        try {

            String keyword =
                    String.join(" ", request.getSkills());

            String location =
                    String.join(" ", request.getLocation());

            String encodedKeyword =
                    URLEncoder.encode(
                            keyword,
                            StandardCharsets.UTF_8
                    );

            String encodedLocation =
                    URLEncoder.encode(
                            location,
                            StandardCharsets.UTF_8
                    );

            String url =
                    "https://jsearch.p.rapidapi.com/search" +
                    "?query=" + encodedKeyword +
                    "%20in%20" + encodedLocation +
                    "&date_posted=month";

            System.out.println("JSearch URL => " + url);
            HttpHeaders headers = new HttpHeaders();

            headers.set(
                    "X-RapidAPI-Key",
                    apiKey
            );

            headers.set(
                    "X-RapidAPI-Host",
                    apiHost
            );

            HttpEntity<String> entity =
                    new HttpEntity<>(headers);

            ResponseEntity<JSearchResponse> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            entity,
                            JSearchResponse.class
                    );

            if (response.getBody() == null ||
                response.getBody().getData() == null) {

                return jobs;
            }
            System.out.println("No Of Jobs Fetched By JSearch ==>"+response.getBody().getData().size());
            for (JSearchJob job :
                    response.getBody().getData()) {

                JobResult result = new JobResult();

                result.setCompanyName(
                        job.getEmployer_name()
                );

                result.setRole(
                        job.getJob_title()
                );

                result.setDescription(
                        job.getJob_description()
                );

                result.setApplyLink(
                        job.getJob_apply_link()
                );

                result.setExperience(
                        "Not Specified"
                );

                result.setSalary(
                        "Not Disclosed"
                );

                result.setSource("JSearch");

                result.setPostedDate(
                        LocalDate.parse(
                                job.getJob_posted_at_datetime_utc()
                                        .substring(0, 10)
                        )
                );

                jobs.add(result);
            }

        }catch (HttpClientErrorException.TooManyRequests e) {

            System.out.println(
                    "⚠️ JSearch Rate Limit Exceeded"
            );

        }
        catch (Exception e) {

            System.out.println(
                    "❌ JSearch API Error: " + e.getMessage()
            );
        }

        return jobs;
    }
}