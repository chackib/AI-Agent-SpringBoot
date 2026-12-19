package com.chakib.aiagent.tools;

import com.chakib.aiagent.model.Lead;
import com.chakib.aiagent.service.LeadService;
import java.util.Locale;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class LeadTools {

    private final LeadService leadService;

    public LeadTools(LeadService leadService) {
        this.leadService = leadService;
    }

    @Tool(description = """
        Save a potential customer who wants a free consultation or follow-up.
        Call this only after the visitor explicitly agrees to have their details saved.
        Never invent missing information. A name, business type, business problem,
        and at least one contact method (email or phone) are required.
        """)
    public String saveLead(
        @ToolParam(description = "Visitor's name") String name,
        @ToolParam(description = "Type of business, for example gym or local shop") String businessType,
        @ToolParam(description = "Visitor's email address", required = false) String email,
        @ToolParam(description = "Visitor's phone or WhatsApp number", required = false) String phone,
        @ToolParam(description = "The repetitive task or business problem they want to improve") String problem,
        @ToolParam(description = "Preferred contact method: EMAIL, PHONE, or WHATSAPP") String preferredContact,
        @ToolParam(description = "Conversation language: fr, ar, or en") String language,
        @ToolParam(description = "True only when the visitor explicitly consented to saving their details") boolean consent
    ) {
        if (!consent) {
            return "Lead not saved: the visitor has not consented.";
        }

        String cleanName = clean(name);
        String cleanBusinessType = clean(businessType);
        String cleanProblem = clean(problem);
        String cleanEmail = clean(email);
        String cleanPhone = clean(phone);

        if (cleanName == null || cleanBusinessType == null || cleanProblem == null) {
            return "Lead not saved: name, business type, and business problem are required.";
        }

        if (cleanEmail == null && cleanPhone == null) {
            return "Lead not saved: an email address or phone number is required.";
        }

        Lead lead = new Lead();
        lead.setName(cleanName);
        lead.setBusinessType(cleanBusinessType);
        lead.setEmail(cleanEmail);
        lead.setPhone(cleanPhone);
        lead.setProblem(cleanProblem);
        lead.setPreferredContact(normalizeUppercase(preferredContact));
        lead.setLanguage(normalizeLowercase(language));

        Lead savedLead = leadService.create(lead);
        return "Lead saved successfully with reference " + savedLead.getId() + ".";
    }

    private String clean(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    private String normalizeUppercase(String value) {
        String cleaned = clean(value);
        return cleaned == null ? null : cleaned.toUpperCase(Locale.ROOT);
    }

    private String normalizeLowercase(String value) {
        String cleaned = clean(value);
        return cleaned == null ? null : cleaned.toLowerCase(Locale.ROOT);
    }
}
