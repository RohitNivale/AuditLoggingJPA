package com.example.audit;

public class Main {
    public static void main(String[] args) {
        AuditService service = new AuditService();
        try {
            service.runDemo();
        } finally {
            service.close();
        }
    }
}
