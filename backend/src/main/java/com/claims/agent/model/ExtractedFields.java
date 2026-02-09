package com.claims.agent.model;
import lombok.Data;

@Data
public class ExtractedFields {
    private String policyNumber;
    private String policyHolderName;
    private String claimType;
    private String description;
    private Double estimatedDamage;
    private String incidentDate;
    private String location;
    private Boolean attachments;
}
