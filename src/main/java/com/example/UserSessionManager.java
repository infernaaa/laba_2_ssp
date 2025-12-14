package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class UserSessionManager {
    private static final String QUERY_USER_CMD = "quser";
    private static final String LOGOFF_CMD = "logoff ";
    private static final String CURRENT_USER = ">" + System.getProperty("user.name");

    public static List<UserSession> getActiveSessions() throws IOException {
        List<UserSession> sessions = new ArrayList<>();

        Process process = Runtime.getRuntime().exec(QUERY_USER_CMD);
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

        String line;
        boolean isFirstLine = true;

        while ((line = reader.readLine()) != null) {
            // Пропуск заголовка
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }

            if (!line.trim().isEmpty()) {
                UserSession session = parseSessionLine(line);
                if (session != null) {
                    sessions.add(session);
                }
            }
        }
        reader.close();
        return sessions;
    }

    public static UserSession parseSessionLine(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length >= 4) {
            String username = parts[0];
            String sessionId = parts[1];
            String sessionName = parts[2];
            return new UserSession(username, sessionId, sessionName);
        }
        return null;
    }

    public static void displaySessions(List<UserSession> sessions) {
        System.out.println("\nНайдено активных сессий: " + sessions.size());
        System.out.println("---------------------------------------------");

        for (UserSession session : sessions) {
            System.out.println("Пользователь: " + session.getUsername() +
                    " | ID: " + session.getSessionId() +
                    " | Сессия: " + session.getSessionId());
        }
    }

    public static void disconnectOtherUsers(List<UserSession> sessions) throws IOException {
        int disconnectedCount = 0;

        for (UserSession session : sessions) {
            try {
                if (!session.getUsername().equals(CURRENT_USER)) {
                    String command = LOGOFF_CMD + session.getSessionId();
                    Process process = Runtime.getRuntime().exec(command);

                    int exitCode = process.waitFor();
                    if (exitCode == 0) {
                        System.out.println("Отключен пользователь: " + session.getUsername());
                        disconnectedCount++;
                    } else {
                        System.err.println("Не удалось отключить пользователя: " + session.getUsername());
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Операция прервана для пользователя: " + session.getUsername());
            }
        }
        System.out.println("\nВсего отключено пользователей: " + disconnectedCount);
    }
}
