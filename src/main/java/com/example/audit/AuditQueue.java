package com.example.audit;

import java.util.ArrayList;
import java.util.List;

public final class AuditQueue {
    private static final ThreadLocal<List<AuditEvent>> EVENTS =
            ThreadLocal.withInitial(ArrayList::new);
    private AuditQueue() {}

    public static void add(AuditEvent event) {
        EVENTS.get().add(event);
    }

    public static List<AuditEvent> drain() {
        List<AuditEvent> copy = new ArrayList<>(EVENTS.get());
        EVENTS.get().clear();
        return copy;
    }

    public static void clear() {
        EVENTS.remove();
    }
}
