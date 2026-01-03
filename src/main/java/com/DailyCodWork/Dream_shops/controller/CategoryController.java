package com.DailyCodWork.Dream_shops.controller;

import com.DailyCodWork.Dream_shops.exception.BaseResponse;
import com.DailyCodWork.Dream_shops.model.Category;
import com.DailyCodWork.Dream_shops.service.CategoryService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/v1/categories")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	@GetMapping("/{id}")
	public ResponseEntity<BaseResponse<Optional<Category>>> getCategoryById(@PathVariable Long id) {
		Optional<Category> category = categoryService.getCategoryById(id);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<Optional<Category>>builder().success(true).response(category).build());
	}

	@GetMapping
	public ResponseEntity<BaseResponse<List<Category>>> GetCategoryByName(@RequestParam String name) {
		List<Category> category = categoryService.getCategoryByName(name);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<List<Category>>builder().success(true).response(category).build());
	}

	@GetMapping("/all")
	public ResponseEntity<BaseResponse<List<Category>>> getAllCategories() {
		List<Category> categories = categoryService.getAllCategories();
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<List<Category>>builder().success(true).response(categories).build());
	}

	@PostMapping("/addCategory")
	public ResponseEntity<BaseResponse<Category>> addCategory(@RequestBody Category category) {
		Category newCategory = categoryService.AddCategory(category);

		return ResponseEntity.status(HttpStatus.CREATED)
			.body(BaseResponse.<Category>builder().success(true).response(newCategory).build());

	}

}
