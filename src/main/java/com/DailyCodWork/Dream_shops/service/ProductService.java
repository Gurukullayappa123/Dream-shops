package com.DailyCodWork.Dream_shops.service;

import com.DailyCodWork.Dream_shops.dto.ProductDto;
import com.DailyCodWork.Dream_shops.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

	ProductDto AddProduct(ProductDto product);

	List<ProductDto> getAllProducts();

	Optional<Product> getProductById(Long productId);

	Product updateProduct(Long productID, Product product);

	void deleteProduct(Long productID);

	List<Product> getProductsByName(String productName);

	List<Product> getProductsByCategoryIdAndBrand(Long categoryId, String brandName);

}
