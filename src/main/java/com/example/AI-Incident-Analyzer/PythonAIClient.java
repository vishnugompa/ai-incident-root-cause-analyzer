package com.aiincident.client;

import com.aiincident.dto.IncidentRequest;
import com.aiincident.dto.IncidentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "python-ai", url = "${python.service.url}")
public interface PythonAIClient {

    @PostMapping("/analyze")
    IncidentResponse analyze(@RequestBody IncidentRequest request);
}