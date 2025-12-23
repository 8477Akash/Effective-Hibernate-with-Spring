package com.akash.assignment_5.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * An attachment entity for {@link Product}s that holds rating information.
 */
@Entity
@Table(name = "product_reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductReview {
    @Id
    private int id;
    private int rating;

    @ManyToOne
    private Product product;

    public ProductReview(int id, int rating) {
        this.id = id;
        this.rating = rating;
    }
}
