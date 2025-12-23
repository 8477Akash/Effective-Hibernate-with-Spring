package com.akash.assignment_4.optimistic;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

/**
 * A very simple representation of a Product that is used for demonstration purposes.
 */
@Entity
@Table(name = "opt_dist_products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@OptimisticLocking(type = OptimisticLockType.DIRTY)
@DynamicUpdate
public class OptimisticDistinctProduct {
    @Id
    private int id;
    private String name;
    private int stock;
}
