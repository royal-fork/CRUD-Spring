package org.ecommerce.project1.service;

import org.ecommerce.project1.model.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    void createCategories(Category category);
    String deleteCategory(Long categoryid);

    Category updateCategory(Category category, Long categoryid);
}

