package com.claims.agent.controller;

import com.claims.agent.model.*;
import com.claims.agent.service.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin
public class ClaimController {

    @Autowired DocumentService documentService;
    @Autowired ExtractionService extractionService;
    @Autowired ValidationService validationService;
    @Autowired RoutingService routingService;

    @PostMapping("/process")
    public ClaimResponse process(@RequestParam("file") MultipartFile file) {
        String text = documentService.extractText(file);
        ExtractedFields fields = extractionService.extract(text);
        List<String> missing = validationService.validate(fields);
        RoutingResult route = routingService.route(fields, missing);

        ClaimResponse response = new ClaimResponse();
        response.setExtractedFields(fields);
        response.setMissingFields(missing);
        response.setRecommendedRoute(route.getRoute());
        response.setReasoning(route.getReason());
        return response;
    }
}
