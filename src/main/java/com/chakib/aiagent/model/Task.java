package com.chakib.aiagent.model;

public record Task(
    long id,
    String description,
    boolean completed
) {}