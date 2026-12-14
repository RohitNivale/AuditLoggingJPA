package com.example.audit;

public final class AuditContext {
    private static final ThreadLocal<String> CURRENT_USER = new ThreadLocal<>();
    private AuditContext() {}

    public static void setCurrentUser(String username) {
        CURRENT_USER.set(username == null || username.isBlank() ? "SYSTEM" : username);
    }

    public static String getCurrentUser() {
        String user = CURRENT_USER.get();
        return user == null ? "SYSTEM" : user;
    }

    public static void clear() {
        CURRENT_USER.remove();
    }
}
