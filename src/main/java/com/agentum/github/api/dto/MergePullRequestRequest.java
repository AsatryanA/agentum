package com.agentum.github.api.dto;

import com.agentum.github.domain.MergeStrategy;
import jakarta.validation.constraints.NotNull;

public record MergePullRequestRequest(
        @NotNull MergeStrategy strategy
) {}
