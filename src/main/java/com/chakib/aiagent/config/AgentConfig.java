package com.chakib.aiagent.config;

import com.chakib.aiagent.tools.LeadTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

@Configuration
public class AgentConfig {

    @Bean
    ChatClient till9Agent(
        ChatClient.Builder builder,
        ResourceLoader resourceLoader,
        LeadTools leadTools
    ) {
        Resource instructions =
            resourceLoader.getResource("classpath:prompts/till9-agent.txt");

        return builder
            .defaultSystem(instructions)
            .defaultTools(leadTools)
            .build();
    }
}
