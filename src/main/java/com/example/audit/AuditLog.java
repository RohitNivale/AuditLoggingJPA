package com.example.audit;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String entityName;
    private String entityId;
    private String action;
    private LocalDateTime eventTime;
    private String username;

    protected AuditLog() {}

    public AuditLog(AuditEvent event) {
        this.entityName = event.entityName();
        this.entityId = event.entityId();
        this.action = event.action();
        this.eventTime = event.eventTime();
        this.username = event.username();
    }

    @Override
    public String toString() {
        return "AuditLog{id=" + id + ", entity='" + entityName + "', entityId='" +
                entityId + "', action='" + action + "', eventTime=" + eventTime +
                ", username='" + username + "'}";
    }
}
