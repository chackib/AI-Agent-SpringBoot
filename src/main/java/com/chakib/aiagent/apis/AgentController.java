package com.chakib.aiagent.apis;

import com.chakib.aiagent.dto.ChatRequest;
import com.chakib.aiagent.dto.ChatResponse;
import com.chakib.aiagent.service.AgentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String reply = agentService.chat(
            request.message().trim(),
            request.conversationId().trim()
        );
        return new ChatResponse(reply);
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}
