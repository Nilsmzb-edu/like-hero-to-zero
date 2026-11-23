package de.iu.ipwa02.dao;

import de.iu.ipwa02.ScientistUser;
import de.iu.ipwa02.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.io.Serializable;

public class ScientistUserDAO implements Serializable {

    private static final long serialVersionUID = 1L;

    // suche einen benutzer anhand des Benutzernamens
    public ScientistUser findByUsername(String username) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<ScientistUser> query = em.createQuery(
                    "SELECT u FROM ScientistUser u WHERE u.username = :username",
                    ScientistUser.class
            );
            query.setParameter("username", username);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
}