package com.aiincident.dto;

import lombok.Data;

@Data
public class IncidentRequest {

    private String serviceName;
    private String severity;
    private String logs;
}