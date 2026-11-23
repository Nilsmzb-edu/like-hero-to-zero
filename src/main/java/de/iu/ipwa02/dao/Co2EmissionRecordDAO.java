package de.iu.ipwa02.dao;

import de.iu.ipwa02.Co2EmissionRecord;
import de.iu.ipwa02.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.io.Serializable;
import java.util.List;

public class Co2EmissionRecordDAO implements Serializable {

    private static final long serialVersionUID = 1L;

    // gib alle CO2-Datensätze zurück, sortiert nach Land und Jahr
    public List<Co2EmissionRecord> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // nimm die Entitäten aus der Datenbank und sortiere sie nach Land und Jahr
            TypedQuery<Co2EmissionRecord> query = em.createQuery(
                    "SELECT r FROM Co2EmissionRecord r ORDER BY r.countryName ASC, r.year DESC",
                    Co2EmissionRecord.class
            );
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // suche nach CO2-Datensätzen für ein bestimmtes Land
    public List<Co2EmissionRecord> findByCountry(String countryName) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Suche nach Datensätzen, die den angegebenen Ländernamen enthalten
            TypedQuery<Co2EmissionRecord> query = em.createQuery(
                    "SELECT r FROM Co2EmissionRecord r WHERE LOWER(r.countryName) LIKE LOWER(:country) ORDER BY r.year DESC",
                    Co2EmissionRecord.class
            );
            query.setParameter("country", "%" + countryName + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // speichere einen neuen Datensatz in der Datenbank
    public void persist(Co2EmissionRecord record) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(record);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    // Aktualisiere einen bestehenden CO2-Datensatz
    public void merge(Co2EmissionRecord record) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(record);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}