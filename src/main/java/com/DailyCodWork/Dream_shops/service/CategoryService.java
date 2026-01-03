package com.DailyCodWork.Dream_shops.service;

import com.DailyCodWork.Dream_shops.model.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

	Optional<Category> getCategoryById(Long categoryId);

	List<Category> getCategoryByName(String categoryName);

	List<Category> getAllCategories();

	Category AddCategory(Category category);

	void deleteCategory(Long categoryId);

	Category updateCategory(Long categoryId, Category category);

}
