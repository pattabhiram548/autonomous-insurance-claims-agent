package com.claims.agent.service;
import com.claims.agent.model.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RoutingService {
    public RoutingResult route(ExtractedFields f, List<String> missing) {
        if (!missing.isEmpty()) return new RoutingResult("Manual Review","Mandatory fields missing");
        if (f.getDescription()!=null && f.getDescription().toLowerCase().matches(".*(fraud|staged|inconsistent).*"))
            return new RoutingResult("Investigation Flag","Suspicious keywords detected");
        if ("injury".equalsIgnoreCase(f.getClaimType()))
            return new RoutingResult("Specialist Queue","Injury related claim");
        if (f.getEstimatedDamage()!=null && f.getEstimatedDamage() < 25000)
            return new RoutingResult("Fast-track","Damage below threshold");
        return new RoutingResult("Standard Processing","Default routing");
    }
}
