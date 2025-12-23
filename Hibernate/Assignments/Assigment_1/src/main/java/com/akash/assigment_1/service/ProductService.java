package com.akash.assigment_1.service;


import com.akash.assigment_1.domain.Product;
import com.akash.assigment_1.domain.ProductReview;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

/**
 * A simple Spring component that acts as a layer on top of the pure database operations.
 */
@Service
public class ProductService {
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Loads a {@link Product} from the underlying database.
     *
     * @param productId the id of the {@link Product} to be loaded
     * @return the {@link Product} instance associated with the given productId or null in case it cannot be found
     */
    @Transactional
    public Collection<ProductReview> getReviewsForProduct(int productId) {
        Product product = entityManager.find(Product.class, productId);
        if (product == null) {
            return null;
        }
        product.getReviews().size();
        return product.getReviews();
    }

    /**
     * Calculates the average rating for a given {@link Product} based on the linked {@link ProductReview}s.
     * <br><br>
     * An average can be a floating point number but this method rather takes the integer part of the number.
     * <br>
     * Example: 13/3 = 4.33 and the integer returned is 4.
     * @param productId the id of the {@link Product}
     * @return the integer average rating
     */
    @Transactional
    public int getAverageRatingForProduct(int productId) {
        TypedQuery<Product> query = entityManager.createQuery("FROM Product p JOIN FETCH p.reviews " +
                                                              "WHERE p.id = :id", Product.class);
        query.setParameter("id", productId);
        Product product = query.getSingleResult();
        List<ProductReview> reviews = product.getReviews();
        int sum = 0;
        for (ProductReview review : reviews) {
            sum += review.getRating();
        }
        return (int) ((double) sum / (double) reviews.size());
    }

    /**
     * Calculates the overall rating for all {@link Product}s available in the database.
     * <br><br>
     * Similar to {@link ProductService#getAverageRatingForProduct}, it only returns the integer part of the average.
     * @return the integer average rating for all the products available
     */
    @Transactional
    public int getOverallAverageRating() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Product> query = cb.createQuery(Product.class);
        Root<Product> root = query.from(Product.class);
        root.fetch("reviews");
        List<Product> products = entityManager.createQuery(query).getResultList();
        int sum = 0;
        int countOfReviews = 0;
        for (Product product : products) {
            List<ProductReview> reviews = product.getReviews();
            countOfReviews += reviews.size();
            for (ProductReview review : reviews) {
                sum += review.getRating();
            }
        }
        return (int) ((double) sum / (double) countOfReviews);
    }
}
