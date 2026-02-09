package com.claims.agent.service;
import com.claims.agent.model.ExtractedFields;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ValidationService {
    public List<String> validate(ExtractedFields f) {
        List<String> missing = new ArrayList<>();
        if (f.getClaimType() == null) missing.add("Claim Type");
        if (f.getEstimatedDamage() == null) missing.add("Estimated Damage");
        if (f.getAttachments() == null) missing.add("Attachments");
        return missing;
    }
}
