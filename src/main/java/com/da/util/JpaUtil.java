package com.da.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JpaUtil {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("jsp");

    public static EntityManager getEm() {
        return emf.createEntityManager();
    }
}