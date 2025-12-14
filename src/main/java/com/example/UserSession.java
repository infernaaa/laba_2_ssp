package com.example;

public class UserSession {

    private String username;
    private String sessionId;
    private String sessionName;

    UserSession(String username, String sessionId, String sessionName) {
        this.username = username;
        this.sessionId = sessionId;
        this.sessionName = sessionName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSessionName() {
        return sessionName;
    }

    public void setSessionName(String sessionName) {
        this.sessionName = sessionName;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
