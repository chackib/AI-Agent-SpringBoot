package com.chakib.aiagent.service;

import com.chakib.aiagent.model.Lead;
import com.chakib.aiagent.repository.LeadRepository;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class LeadService {

    private final LeadRepository leadRepository;

    public LeadService(LeadRepository leadRepository) {
        this.leadRepository = leadRepository;
    }

    public Lead create(Lead lead) {
        Objects.requireNonNull(lead, "lead must not be null");

        lead.setId(null);
        lead.setStatus("NEW");
        lead.setCreatedAt(Instant.now());

        return leadRepository.save(lead);
    }

    public List<Lead> findAll() {
        return leadRepository.findAll(
            Sort.by(Sort.Direction.DESC, "createdAt")
        );
    }
}
