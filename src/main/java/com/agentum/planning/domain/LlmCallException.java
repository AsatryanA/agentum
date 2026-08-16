package com.agentum.planning.domain;

public class LlmCallException extends RuntimeException {
    public LlmCallException(String message, Throwable cause) { super(message, cause); }
}
