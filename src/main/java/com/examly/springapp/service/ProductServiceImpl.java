package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.Category;

@Service
public class ProductServiceImpl implements ProductService {

    private List<Product> products = new ArrayList<>();
    
    @Autowired
    private CategoryService categoryService;

    @Override
    public Product addProduct(Product product) {
        product.setProductId(1L);
        // If category is provided, get the actual category from category service
        if (product.getCategory() != null && product.getCategory().getCategoryId() != null) {
            Category category = categoryService.getCategoryById(product.getCategory().getCategoryId());
            product.setCategory(category);
        }
        products.add(product);
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product getProductById(Long id) {
        if (products.isEmpty()) return null;
        return products.get(0);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        if (products.isEmpty()) return null;

        Product existing = products.get(0);
        existing.setProductName(product.getProductName());
        existing.setPrice(product.getPrice());
        if (product.getCategory() != null && product.getCategory().getCategoryId() != null) {
            Category category = categoryService.getCategoryById(product.getCategory().getCategoryId());
            existing.setCategory(category);
        }
        return existing;
    }

    @Override
    public void deleteProduct(Long id) {
        products.clear();
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return products.stream()
                .filter(p -> p.getCategory() != null && 
                           categoryName.equals(p.getCategory().getCategoryName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> getProductByName(String productName) {
        return products.stream()
                .filter(p -> productName.equals(p.getProductName()))
                .collect(Collectors.toList());
    }
}
