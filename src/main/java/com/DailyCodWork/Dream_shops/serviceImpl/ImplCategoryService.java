package com.DailyCodWork.Dream_shops.serviceImpl;

import com.DailyCodWork.Dream_shops.exception.CategoriesNotfoundException;
import com.DailyCodWork.Dream_shops.exception.CategoryNotFoundException;
import com.DailyCodWork.Dream_shops.exception.InValidCategoryDetails;
import com.DailyCodWork.Dream_shops.model.Category;
import com.DailyCodWork.Dream_shops.repository.CategoryRepository;
import com.DailyCodWork.Dream_shops.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImplCategoryService implements CategoryService {

	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public Optional<Category> getCategoryById(Long categoryId) {
		Optional<Category> category;
		try {
			category = categoryRepository.findById(categoryId);
		}
		catch (Exception e) {
			throw new CategoryNotFoundException("Category with id " + categoryId + " not found" + e.getMessage());
		}
		return category;

	}

	@Override
	public List<Category> getCategoryByName(String categoryName) {
		List<Category> category;
		try {
			category = categoryRepository.findByName(categoryName);
		}
		catch (Exception e) {
			throw new CategoryNotFoundException("category with name " + categoryName + " not found" + e.getMessage());
		}
		return category;
	}

	@Override
	public List<Category> getAllCategories() {
		List<Category> categories;
		try {
			categories = categoryRepository.findAll();

		}
		catch (Exception e) {
			throw new CategoriesNotfoundException("No categories found" + e.getMessage());
		}
		return categories;
	}

	@Override
	public Category AddCategory(Category category) {

		Category savedCategory;
		try {
			savedCategory = categoryRepository.save(category);
		}
		catch (Exception e) {
			throw new InValidCategoryDetails("Invalid category details provided" + e.getMessage());
		}
		return savedCategory;
	}

	@Override
	public void deleteCategory(Long categoryId) {

	}

	@Override
	public Category updateCategory(Long categoryId, Category category) {
		return null;
	}

}
