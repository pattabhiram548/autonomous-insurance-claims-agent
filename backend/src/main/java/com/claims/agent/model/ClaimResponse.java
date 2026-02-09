package com.claims.agent.model;
import lombok.Data;
import java.util.List;

@Data
public class ClaimResponse {
    private ExtractedFields extractedFields;
    private List<String> missingFields;
    private String recommendedRoute;
    private String reasoning;
}
