package com.example;

import java.util.List;

import static com.example.UserSessionManager.*;

public class Main {
    public static void main(String[] args) {
        try {
            List<UserSession> sessions = getActiveSessions();
            if (sessions.isEmpty()) {
                System.out.println("Активных сессий не найдено.");
                return;
            }
            displaySessions(sessions);
            disconnectOtherUsers(sessions);

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
