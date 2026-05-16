package com.aiincident.controller;

import com.aiincident.dto.IncidentRequest;
import com.aiincident.dto.IncidentResponse;
import com.aiincident.service.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
@CrossOrigin("*")
public class IncidentController {

    private final IncidentService incidentService;

    @PostMapping("/analyze")
    public ResponseEntity<IncidentResponse> analyze(
            @RequestBody IncidentRequest request) {

        return ResponseEntity.ok(
                incidentService.analyzeIncident(request)
        );
    }
}