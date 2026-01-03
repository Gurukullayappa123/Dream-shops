package com.DailyCodWork.Dream_shops.serviceImpl;

import com.DailyCodWork.Dream_shops.config.CacheNames;
import com.DailyCodWork.Dream_shops.dto.ProductDto;
import com.DailyCodWork.Dream_shops.exception.ProductNotFoundException;
import com.DailyCodWork.Dream_shops.model.Product;
import com.DailyCodWork.Dream_shops.repository.ProductRepository;
import com.DailyCodWork.Dream_shops.service.ProductService;
import jakarta.validation.ValidationException;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class ImplProductService implements ProductService {

	private final ProductRepository productRepository;


    @CachePut(value = CacheNames.PRODUCT, key = "#result.id")
	@Override
	public ProductDto AddProduct(ProductDto product) {

		if (product.getId() != null && productRepository.existsById((product.getId()))) {
			throw new ValidationException("Product with id " + product.getId() + " already exists");
		}
		Product toSave = ProductDto.toEntity(product);
		Product saveProduct;
		try {
			saveProduct = productRepository.save(toSave);
		}
		catch (Exception e) {
			throw new ValidationException("failed to save product " + e.getMessage());
		}
		return Product.fromEntity(saveProduct);
	}

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> products = productRepository.findAll();
		List<ProductDto> productsDtos = products.stream().map(Product::fromEntity).toList();
		if (productsDtos.isEmpty()) {
			throw new ProductNotFoundException("No products found");
		}
		else {
			return productsDtos;
		}
	}

    @Cacheable(value="products",key="#productId")
	@Override
	public Optional<Product> getProductById(Long productId) {

		Optional<Product> product;
		try {
			product = productRepository.findById(productId);
		}
		catch (Exception e) {
			throw new ProductNotFoundException("Product with id " + productId + " not found");
		}
		return product;
	}
    @CachePut(value = CacheNames.PRODUCT, key = "#product.id")
    @Override
	public Product updateProduct(Long productID, Product product) {
		Optional<Product> existingProduct = productRepository.findById(productID);
		if (existingProduct.isPresent()) {
			Product prod = existingProduct.get();
			prod.setName(product.getName());
			prod.setDescription(product.getDescription());
			prod.setBrand(product.getBrand());
			prod.setPrice(product.getPrice());
			prod.setInventory(product.getInventory());
			prod.setCategory(product.getCategory());
			return productRepository.save(prod);
		}
		else {
			throw new ProductNotFoundException("Product with Id " + productID + "NoT found");
		}

	}

    @CacheEvict(value= CacheNames.PRODUCT,key="#productID")
	@Override
	public void deleteProduct(Long productID) {
		if (!productRepository.existsById(productID)) {
			throw new ProductNotFoundException("Product with ID" + productID + "Not found");
		}
		else {
			productRepository.deleteWithProductID(productID);
		}
	}

	@Override
	public List<Product> getProductsByName(String productName) {
		return productRepository.fetchProductByName(productName);

	}

	@Override
	public List<Product> getProductsByCategoryIdAndBrand(Long categoryId, String brandName) {
		List<Product> products = productRepository.fetchByCategoryidAndBrand(categoryId, brandName);
		if (products.isEmpty()) {
			throw new ProductNotFoundException(
					"No products found for categoryId " + categoryId + "and brand " + brandName);
		}
		return products;

	}

}
