package com.chakib.aiagent.dto;

import com.chakib.aiagent.model.Lead;
import java.time.Instant;

public record LeadResponse(
    String id,
    String name,
    String businessType,
    String email,
    String phone,
    String problem,
    String preferredContact,
    String language,
    String status,
    Instant createdAt
) {
    public static LeadResponse from(Lead lead) {
        return new LeadResponse(
            lead.getId(),
            lead.getName(),
            lead.getBusinessType(),
            lead.getEmail(),
            lead.getPhone(),
            lead.getProblem(),
            lead.getPreferredContact(),
            lead.getLanguage(),
            lead.getStatus(),
            lead.getCreatedAt()
        );
    }
}
