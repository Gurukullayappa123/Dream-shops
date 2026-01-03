package com.DailyCodWork.Dream_shops.dto;

import com.DailyCodWork.Dream_shops.model.Category;
import com.DailyCodWork.Dream_shops.model.Product;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class ProductDto {

	private Long Id;

	private String name;

	private String description;

	private String brand;

	private Double price;

	private int inventory;

	private Long categoryId;

	private Category category;

	public static Product toEntity(ProductDto product) {
		return Product.builder()
			.Id(product.getId())
			.name(product.getName())
			.description(product.getDescription())
			.brand(product.getBrand())
			.price(product.getPrice())
			.inventory(product.getInventory())
			.category(product.getCategory())
			.build();
	}

	public ProductDto fromRequest(Product dto) {
		if (dto == null)
			return null;
		return ProductDto.builder()
			.Id(dto.getId())
			.name(dto.getName())
			.description(dto.getDescription())
			.brand(dto.getBrand())
			.price(dto.getPrice())
			.inventory(dto.getInventory())
			.category(dto.getCategory())
			.build();

	}

}
