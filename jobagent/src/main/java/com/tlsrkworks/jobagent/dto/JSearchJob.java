package com.tlsrkworks.jobagent.dto;

import lombok.Data;

@Data
public class JSearchJob {

    private String job_title;
    private String employer_name;
    private String job_description;
    private String job_apply_link;
    private String job_city;
    private String job_country;
    private String job_employment_type;
    private String job_posted_at_datetime_utc;
}