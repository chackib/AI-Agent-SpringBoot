package com.chakib.aiagent.apis;

import com.chakib.aiagent.dto.ChatRequest;
import com.chakib.aiagent.dto.ChatResponse;
import com.chakib.aiagent.service.TaskAgentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/task-agent")
public class TaskAgentController {

    private final TaskAgentService taskAgentService;

    public TaskAgentController(
        TaskAgentService taskAgentService
    ) {
        this.taskAgentService = taskAgentService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(
        @Valid @RequestBody ChatRequest request
    ) {
        String reply = taskAgentService.run(
            request.message().trim(),
            request.conversationId().trim()
        );

        return new ChatResponse(reply);
    }
}
