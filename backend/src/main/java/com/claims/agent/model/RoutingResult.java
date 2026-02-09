package com.claims.agent.model;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RoutingResult {
    private String route;
    private String reason;
}
