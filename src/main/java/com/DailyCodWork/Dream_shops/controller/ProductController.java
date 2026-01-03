package com.DailyCodWork.Dream_shops.controller;

import com.DailyCodWork.Dream_shops.dto.ProductDto;
import com.DailyCodWork.Dream_shops.exception.BaseResponse;
import com.DailyCodWork.Dream_shops.model.Product;
import com.DailyCodWork.Dream_shops.rabbitmq.ProductProducer;
import com.DailyCodWork.Dream_shops.request.AddProductRequest;
import com.DailyCodWork.Dream_shops.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static java.lang.Math.log;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/v1/products")
public class ProductController {

	@Autowired
	private final ProductService productService;

	@Autowired
	private final ProductProducer productProducer;

	@PostMapping
	public ResponseEntity<BaseResponse<ProductDto>> addProduct(@RequestBody AddProductRequest product) {
		ProductDto createdProduct = productService.AddProduct(product.DtoToRequest(product));
		productProducer.sendMessage(ProductDto.toEntity(createdProduct));
		return ResponseEntity.status(HttpStatus.CREATED)
			.body(BaseResponse.<ProductDto>builder().success(true).response(createdProduct).build());
	}

	@GetMapping("/all")
	public ResponseEntity<BaseResponse<List<ProductDto>>> getAllProducts() {
		List<ProductDto> productDtos = productService.getAllProducts();
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<List<ProductDto>>builder().success(true).response(productDtos).build());
	}

	@GetMapping("/{productId}")
	public ResponseEntity<BaseResponse<Optional<Product>>> getProductByID(@PathVariable Long productId) {
		Optional<Product> product = productService.getProductById(productId);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<Optional<Product>>builder().success(true).response(product).build());
	}

	@PutMapping("/update")
	public ResponseEntity<BaseResponse<Product>> UpdateProduct(@RequestBody Product product) {
		Product products = productService.updateProduct(product.getId(), product);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<Product>builder().success(true).response(products).build());

	}

	@DeleteMapping("/delete/{productID}")
	public ResponseEntity<BaseResponse<String>> deleteProduct(@PathVariable Long productID) {
		productService.deleteProduct(productID);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<String>builder().success(true).response("product Deleted Successfully").build());
	}

	@GetMapping("/ByName")
	public ResponseEntity<BaseResponse<List<Product>>> getProductsByName(@RequestParam String productName) {
		List<Product> products = productService.getProductsByName(productName);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<List<Product>>builder().success(true).response(products).build());
	}

	@GetMapping("/filter")
	public ResponseEntity<BaseResponse<List<Product>>> getBYCategoryIdAndBrand(@RequestParam Long categoryId,
			@RequestParam String brandName) {
		List<Product> products = productService.getProductsByCategoryIdAndBrand(categoryId, brandName);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<List<Product>>builder().success(true).response(products).build());
	}

}
