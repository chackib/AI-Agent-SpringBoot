package com.chakib.aiagent.apis;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/getInfo")
    public Map<String, Object> getInfo() {
        return Map.of(
            "application", "AI-Agent",
            "status", "UP",
            "timestamp", Instant.now().toString()
        );
    }
}
