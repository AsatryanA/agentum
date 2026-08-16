package com.agentum.jira;

public record JiraTicket(
        String key,
        String summary,
        String description,
        String status,
        String issueType
) {}
