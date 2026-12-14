package com.example.audit;

import java.time.LocalDateTime;

public record AuditEvent(String entityName, String entityId, String action,
                         LocalDateTime eventTime, String username) {}
