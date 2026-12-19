package com.chakib.aiagent.model;

import java.time.Instant;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "leads")

@Getter
@Setter
public class Lead {

    @Id
    private String id;

    private String name;
    private String businessType;
    private String email;
    private String phone;
    private String problem;
    private String preferredContact;
    private String language;
    private String status;
    private Instant createdAt;

    public Lead() {
        this.createdAt = Instant.now();
        this.status = "NEW";
    }
}