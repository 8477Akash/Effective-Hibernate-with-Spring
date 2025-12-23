package com.akash.assignment_5.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * A very simple representation of a Company that is used for demonstration purposes.
 */
@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    @Id
    private int id;
    private int productCount;
    @Version
    private int version;


    public Company(int id, int productCount) {
        this.id = id;
        this.productCount = productCount;
    }
}
