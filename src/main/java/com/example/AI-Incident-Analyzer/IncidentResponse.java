package com.aiincident.dto;

import lombok.Data;

import java.util.List;

@Data
public class IncidentResponse {

    private String incident;
    private String rootCause;
    private String confidence;
    private List<String> recommendedAction;
}