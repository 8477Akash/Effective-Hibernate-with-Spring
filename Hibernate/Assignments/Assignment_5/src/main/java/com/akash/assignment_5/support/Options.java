package com.akash.assignment_5.support;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Component;

@Component
public class Options {
    @PersistenceContext
    private EntityManager entityManager;

    public int globalBatchSize() {
        return entityManager.getEntityManagerFactory().unwrap(SessionFactory.class).getSessionFactoryOptions().getJdbcBatchSize();
    }
}
