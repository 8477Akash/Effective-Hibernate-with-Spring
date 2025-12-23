package com.akash.assignment_2.service;


import com.akash.assignment_2.domain.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * The class that can be used to interact with the {@link Product} entity on a database level.
 */
@Repository
public class ProductRepository {
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Loads a {@link Product} from the database.
     * @param id the id of the {@link Product} to be loaded
     * @return the {@link Product} instance associated with the given id or null in case it cannot be found
     */
    @Transactional
    public Product find(int id) {
        return entityManager.find(Product.class, id);
    }

    /**
     * Saves the given product to the database.
     * @param product the product to be saved
     */
    @Transactional
    public void save(Product product) {
        entityManager.merge(product);
    }

    /**
     * Persists the given product to the database.
     * @param product the product to be persisted
     */
    @Transactional
    public void persist(Product product) {
        entityManager.persist(product);
    }
}
