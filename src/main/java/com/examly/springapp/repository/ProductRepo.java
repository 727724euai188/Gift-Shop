package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE p.category.categoryName = ?1")
    List<Product> findProductsByCategoryName(String categoryName);

    @Query("SELECT p FROM Product p WHERE p.productName = ?1")
    List<Product> findProductsByName(String productName);
}
