package de.iu.ipwa02.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory emf;

    static {
        // try-catch-Block, um sicherzustellen, dass die EntityManagerFactory korrekt initialisiert wird
        try {
            // Lade die Persistence Unit aus der persistence.xml
            emf = Persistence.createEntityManagerFactory("HeroToZeroPU");
        } catch (Throwable ex) {
            System.err.println("Initial EntityManagerFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // wird aufgerufen, wenn die Anwendung beendet wird, um die EntityManagerFactory zu schließen
    public static void shutdown() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}