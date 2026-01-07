package org.ecommerce.project1.controller;

import org.ecommerce.project1.model.Category;
import org.ecommerce.project1.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/public/categories")
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }


    @PostMapping("/public/categories")
    public String addCategory(@RequestBody Category category) {
        categoryService.createCategories(category);
        return "category added";
    }

    @DeleteMapping("/admin/categories/{categoryid}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryid) {
        try {
            String status=categoryService.deleteCategory(categoryid);
            return new ResponseEntity<>(status, HttpStatus.OK);

        }catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getReason(),e.getStatusCode());

        }

    }
    @PutMapping("/api/public/categories/{categoryid}")
    public ResponseEntity<Category> updateCategory(
            @RequestBody Category category,
            @PathVariable Long categoryid) {

        Category updated = categoryService.updateCategory(category, categoryid);
        System.out.println("PUT HIT: " + categoryid);
        return ResponseEntity.ok(updated);
    }
    @PutMapping("/test-put")
    public String testPut() {
        System.out.println("PUT TEST HIT");
        return "OK";
    }

}


