package com.chakib.aiagent.apis;

import com.chakib.aiagent.dto.LeadResponse;
import com.chakib.aiagent.service.LeadService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/leads")
public class AdminLeadController {

    private final LeadService leadService;

    public AdminLeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @GetMapping
    public List<LeadResponse> findAll() {
        return leadService.findAll()
            .stream()
            .map(LeadResponse::from)
            .toList();
    }
}
