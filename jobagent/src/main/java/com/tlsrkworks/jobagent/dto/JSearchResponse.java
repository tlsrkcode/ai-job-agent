package com.tlsrkworks.jobagent.dto;

import lombok.Data;

import java.util.List;

@Data
public class JSearchResponse {

    private List<JSearchJob> data;
}