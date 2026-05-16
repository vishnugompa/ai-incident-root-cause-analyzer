package com.aiincident.service;

import com.aiincident.client.PythonAIClient;
import com.aiincident.dto.IncidentRequest;
import com.aiincident.dto.IncidentResponse;
import com.aiincident.entity.IncidentEntity;
import com.aiincident.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class IncidentService {
private final PythonAIClient pythonAIClient;
    private final IncidentRepository incidentRepository;

    public IncidentResponse analyzeIncident(IncidentRequest request) {

        IncidentResponse aiResponse = pythonAIClient.analyze(request);

        IncidentEntity entity = new IncidentEntity();
        entity.setServiceName(request.getServiceName());
        entity.setSeverity(request.getSeverity());
        entity.setLogs(request.getLogs());
        entity.setRootCause(aiResponse.getRootCause());
        entity.setConfidence(aiResponse.getConfidence());
        entity.setCreatedAt(LocalDateTime.now());

        incidentRepository.save(entity);

        return aiResponse;
    }
}