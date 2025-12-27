package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;

@Service
public class CategoryServiceImpl implements CategoryService {

    private List<Category> categories = new ArrayList<>();

    @Override
    public Category addCategory(Category category) {
        category.setCategoryId(1L);
        categories.add(category);
        return category;
    }

    @Override
    public List<Category> getAllCategories() {
        return categories;
    }

    @Override
    public Category getCategoryById(Long id) {
        if (categories.isEmpty()) return null;
        return categories.get(0);
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        if (categories.isEmpty()) return null;
        Category existing = categories.get(0);
        existing.setCategoryName(category.getCategoryName());
        return existing;
    }

    @Override
    public void deleteCategory(Long id) {
        categories.clear();
    }

    @Override
    public Page<Category> getCategoriesWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("categoryName").ascending());

        int start = Math.min((int) pageable.getOffset(), categories.size());
        int end = Math.min(start + pageable.getPageSize(), categories.size());

        List<Category> pageContent = categories.subList(start, end);

        return new PageImpl<>(pageContent, pageable, categories.size());
    }
}
