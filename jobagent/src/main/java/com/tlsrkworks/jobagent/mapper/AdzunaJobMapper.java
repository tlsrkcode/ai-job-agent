package com.tlsrkworks.jobagent.mapper;

import com.tlsrkworks.jobagent.dto.AdzunaJob;
import com.tlsrkworks.jobagent.dto.JobResult;
import com.tlsrkworks.jobagent.provider.AdzunaJobProvider;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AdzunaJobMapper {

    @Mapping(target = "companyName", source = "company.displayName")
    @Mapping(target = "role", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "applyLink", source = "redirectUrl")
    @Mapping(target = "experience", constant = "Varies")
    @Mapping(target = "source", constant = "Adzuna")
    @Mapping(target = "salary", expression = "java(formatSalary(job))")
    @Mapping(target = "matchReason", ignore = true) // set manually later
    JobResult toJobResult(AdzunaJob job);
    List<JobResult> toJobResults(List<AdzunaJob> jobs);
    // 🔹 Custom salary formatter
    default String formatSalary(AdzunaJob job) {
        if (job.getSalaryMin() != null && job.getSalaryMax() != null) {
            return job.getSalaryMin() + " - " + job.getSalaryMax();
        }
        return "Not disclosed";
    }
}