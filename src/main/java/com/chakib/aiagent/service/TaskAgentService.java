package com.chakib.aiagent.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class TaskAgentService {

    private final ChatClient taskAgent;

    public TaskAgentService(
        @Qualifier("till9Agent") ChatClient taskAgent
    ) {
        this.taskAgent = taskAgent;
    }

    public String run(String message) {
        return taskAgent.prompt()
            .user(message)
            .call()
            .content();
    }
}