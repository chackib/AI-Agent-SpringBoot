package com.chakib.aiagent.repository;

import com.chakib.aiagent.model.Lead;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LeadRepository extends MongoRepository<Lead, String> {
}