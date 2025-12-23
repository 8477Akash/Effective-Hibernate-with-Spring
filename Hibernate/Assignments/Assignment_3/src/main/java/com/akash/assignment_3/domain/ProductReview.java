package com.akash.assignment_3.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "product_reviews")
public class ProductReview {
    @Id
    private int id;
    private int rating;

    @ManyToOne
    private Product product;

    public ProductReview() {
    }

    public int getId() {
        return id;
    }

    public int getRating() {
        return rating;
    }

    public Product getProduct() {
        return product;
    }
}
