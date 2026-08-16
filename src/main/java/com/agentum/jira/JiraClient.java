package com.agentum.jira;

public interface JiraClient {
    JiraTicket fetch(String jiraKey);
}
