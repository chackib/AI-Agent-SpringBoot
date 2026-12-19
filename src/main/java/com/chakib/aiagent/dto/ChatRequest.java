package com.chakib.aiagent.dto;


import jakarta.validation.constraints.NotBlank;

public record ChatRequest(
    @NotBlank(message = "Message must not be empty")
    String message,

    @NotBlank(message = "Conversation ID must not be empty")
    String conversationId
) {}
