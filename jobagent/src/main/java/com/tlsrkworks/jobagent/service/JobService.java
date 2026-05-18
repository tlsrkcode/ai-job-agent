package com.tlsrkworks.jobagent.service;

import com.tlsrkworks.jobagent.dto.JobRequest;
import com.tlsrkworks.jobagent.dto.JobResponse;
import com.tlsrkworks.jobagent.dto.JobResult;
import com.tlsrkworks.jobagent.provider.JobProvider;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

@Service
public class JobService {

    private final List<JobProvider> providers;
    private final ExecutorService executor;

    // ✅ Constructor Injection
    public JobService(List<JobProvider> providers) {
        this.providers = providers;
        this.executor = Executors.newFixedThreadPool(Math.min(providers.size(), 5));
    }

    // ✅ Main method
    public JobResponse getJobs(JobRequest request) {

        List<CompletableFuture<List<JobResult>>> futures = providers.stream()
                .map(provider -> CompletableFuture.supplyAsync(() -> {
                    try {
                        request.setKeywords();
                        return provider.fetchJobs(request);
                    } catch (Exception e) {
                        return Collections.<JobResult>emptyList();
                    }
                }, executor))
                .toList();

        List<JobResult> allJobs = futures.stream()
                .map(CompletableFuture::join)
                .flatMap(List::stream)
                .toList();

        // ✅ Dedup + rank
        allJobs = deduplicate(allJobs, request);

        allJobs.forEach(job -> {
            job.setMatchReason(buildMatchReason(job, request));
            job.setMatchScore(calculateMatchPercentage(job, request));
        });

        rankJobs(allJobs, request);

        // ✅ Total BEFORE pagination
        int total = allJobs.size();
        if(allJobs.size() > 100) {
            allJobs = allJobs.subList(0, 100);
        }

        allJobs.sort(
                Comparator
                        .comparing(JobResult::getPostedDate,
                                Comparator.nullsLast(
                                        Comparator.reverseOrder()
                                ))
                        .thenComparing(
                                JobResult::getMatchScore,
                                Comparator.reverseOrder()
                        )
        );

        // ✅ Final pagination
        /**
        List<JobResult> pagedJobs =
                paginate(allJobs, request.getPage(), request.getSize());

        return new JobResponse(
                "Jobs fetched successfully",
                pagedJobs,
                total,
                request.getPage(),
                request.getSize()
        );
         **/
        List<JobResult> pagedJobs =
                paginate(allJobs, request.getPage(), request.getSize());

        return new JobResponse(
                pagedJobs,
                allJobs.size()
        );
    }

    //  Deduplication
    private List<JobResult> deduplicate(List<JobResult> jobs, JobRequest request) {

        Map<String, JobResult> unique = new LinkedHashMap<>();

        for (JobResult job : jobs) {

            String key = buildKey(job);

            if (!unique.containsKey(key)) {
                unique.put(key, job);
            } else {
                JobResult existing = unique.get(key);
                unique.put(key, pickBetter(existing, job, request));
            }
        }

        return new ArrayList<>(unique.values());
    }

    // 🔑 Unique key
    private String buildKey(JobResult job) {

        // ✅ Strongest identifier
        if (job.getApplyLink() != null && !job.getApplyLink().isEmpty()) {
            return normalize(job.getApplyLink());
        }

        // ✅ Fallback
        return normalize(job.getCompanyName()) + "|" +
                normalize(job.getRole());
    }

    // 🔤 Normalize
    private String normalize(String value) {
        return value == null ? "" :
                value.toLowerCase()
                        .replaceAll("[^a-z0-9]", "");
    }

    // 🏆 Pick better job
    private JobResult pickBetter(JobResult a, JobResult b, JobRequest request) {
        return score(b, request) > score(a, request) ? b : a;
    }

    // 📊 Ranking

    private void rankJobs(List<JobResult> jobs, JobRequest request) {

        jobs.sort((a, b) -> {
            int scoreA = score(a, request);
            int scoreB = score(b, request);
            return Integer.compare(scoreB, scoreA);
        });
    }

    // 🧠 Scoring
    private int score(JobResult job, JobRequest request) {

        int score = 0;

        // 🔹 Normalize text
        String role = normalize(job.getRole());
        String desc = normalize(job.getDescription());

        // =========================
        // ✅ 1. Skill Match (50 pts)
        // =========================
        for (String skill : request.getSkills()) {
            String s = normalize(skill);

            if (role.contains(s)) score += 20;
            if (desc.contains(s)) score += 10;
        }

        // =========================
        // ✅ 2. Role Match (30 pts)
        // =========================
        for (String r : request.getRoles()) {
            String rr = normalize(r);

            if (role.contains(rr)) score += 30;
        }

        // =========================
        // ✅ 3. Keywords (20 pts)
        // =========================
        if (request.getKeywords() != null) {
            for (String k : request.getKeywords()) {
                String kk = normalize(k);

                if (desc.contains(kk)) score += 10;
            }
        }

        // =========================
        // ✅ 4. Salary bonus (10 pts)
        // =========================
        if (job.getSalary() != null &&
                !job.getSalary().equalsIgnoreCase("Not disclosed")) {
            score += 10;
        }

        // =========================
        // ✅ 5. Source Priority (10 pts)
        // =========================
        if ("Adzuna".equalsIgnoreCase(job.getSource())) {
            score += 10;
        }

        return score;
    }

    private List<JobResult> paginate(List<JobResult> jobs, int page, int size) {

        int start = page * size;
        int end = Math.min(start + size, jobs.size());

        if (start >= jobs.size()) {
            return Collections.emptyList();
        }

        return jobs.subList(start, end);
    }

    private String buildMatchReason(JobResult job, JobRequest request) {

        List<String> matches = new ArrayList<>();

        String role = normalize(job.getRole());
        String desc = normalize(job.getDescription());

        for (String skill : request.getSkills()) {
            if (role.contains(normalize(skill)) ||
                    desc.contains(normalize(skill))) {
                matches.add(skill);
            }
        }

        if (!matches.isEmpty()) {
            return "Matched skills: " + String.join(", ", matches);
        }

        return "General match based on your profile";
    }

    private int calculateMatchPercentage(JobResult job, JobRequest request) {

        int rawScore = score(job, request);

        // 🔥 Max possible score (based on your logic)
        int maxScore = 100;

        int percentage = (int) (((double) rawScore / maxScore) * 100);

        return Math.min(percentage, 100);
    }
}