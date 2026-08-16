package com.agentum.llm.config;

import com.agentum.llm.Provider;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties("app.llm")
public record LlmProperties(
        Duration requestTimeout,
        Provider defaultProvider,
        ProviderConfig openai,
        ProviderConfig anthropic,
        ProviderConfig bedrock,
        ProviderConfig ollama,
        ProviderConfig lmstudio
) {
    public record ProviderConfig(
            boolean enabled,
            String apiKey,
            String defaultModel,
            String baseUrl,
            String region
    ) {}
}
