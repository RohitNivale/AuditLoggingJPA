package com.example.audit;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class AuditService {
    private final EntityManagerFactory emf;

    public AuditService() {
        this.emf = Persistence.createEntityManagerFactory("auditPU");
    }

    public void runDemo() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            AuditContext.setCurrentUser("rohit");
            Product product = new Product("P-101", "Wireless Mouse", 599.00);
            em.persist(product);
            em.flush();
            saveQueuedAuditLogs(em);
            em.getTransaction().commit();

            em.getTransaction().begin();
            AuditContext.setCurrentUser("admin");
            Product existing = em.find(Product.class, "P-101");
            existing.setPrice(699.00);
            em.flush();
            saveQueuedAuditLogs(em);
            em.getTransaction().commit();

            em.getTransaction().begin();
            AuditContext.setCurrentUser("rohit");
            Product toDelete = em.find(Product.class, "P-101");
            em.remove(toDelete);
            em.flush();
            saveQueuedAuditLogs(em);
            em.getTransaction().commit();

            printAuditLogs(em);
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            AuditQueue.clear();
            throw ex;
        } finally {
            AuditContext.clear();
            AuditQueue.clear();
            em.close();
        }
    }

    private void saveQueuedAuditLogs(EntityManager em) {
        for (AuditEvent event : AuditQueue.drain()) {
            em.persist(new AuditLog(event));
        }
        em.flush();
    }

    private void printAuditLogs(EntityManager em) {
        TypedQuery<AuditLog> query = em.createQuery(
                "SELECT a FROM AuditLog a ORDER BY a.id", AuditLog.class);
        List<AuditLog> logs = query.getResultList();
        System.out.println("\n========== AUDIT LOGS ==========");
        logs.forEach(System.out::println);
        System.out.println("Total audit records: " + logs.size());
    }

    public void close() {
        if (emf.isOpen()) emf.close();
    }
}
