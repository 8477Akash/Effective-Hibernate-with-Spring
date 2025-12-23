package com.akash.statetransition;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class ProductService {

   @PersistenceContext
   EntityManager entityManager;


   @Transactional
    public Product find(int id){
        return  entityManager.find(Product.class,id);
    }

    @Transactional
    public void decrementStock(Integer id) {
       Product product = find(id);
       product.setStock(product.getStock() - 1);
       entityManager.merge(product);
    }

    @Transactional
    public void create(int id, int stock) {
       Product product = new Product(id,stock);
       entityManager.merge(product);
    }
}
