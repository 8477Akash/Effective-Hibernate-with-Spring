package com.akash.assignment_4.optimistic;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * A very simple representation of a Product that is used for demonstration purposes.
 */
@Entity
@Table(name = "opt_products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OptimisticProduct {
    @Id
    private int id;
    private String name;
    private int stock;
}
