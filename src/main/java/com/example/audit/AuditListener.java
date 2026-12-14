package com.example.audit;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;
import java.time.LocalDateTime;

public class AuditListener {
    @PrePersist
    public void beforeInsert(Object entity) {
        record(entity, "INSERT");
    }

    @PreUpdate
    public void beforeUpdate(Object entity) {
        record(entity, "UPDATE");
    }

    @PreRemove
    public void beforeDelete(Object entity) {
        record(entity, "DELETE");
    }

    private void record(Object entity, String action) {
        String id = entity instanceof Product product
                ? product.getId() : "UNKNOWN";
        AuditQueue.add(new AuditEvent(
                entity.getClass().getSimpleName(),
                id,
                action,
                LocalDateTime.now(),
                AuditContext.getCurrentUser()
        ));
    }
}
