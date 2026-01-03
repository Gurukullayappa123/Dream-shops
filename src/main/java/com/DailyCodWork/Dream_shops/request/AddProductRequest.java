package com.DailyCodWork.Dream_shops.request;

import com.DailyCodWork.Dream_shops.dto.ProductDto;
import com.DailyCodWork.Dream_shops.model.Category;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddProductRequest {

	private Long Id;

	private String name;

	private String description;

	private String brand;

	private Double price;

	private int inventory;

	private Category category;

	public ProductDto DtoToRequest(AddProductRequest product) {
		if (product == null)
			return null;
		return ProductDto.builder()
			.Id(product.getId())
			.name(product.getName())
			.description(product.getDescription())
			.brand(product.getBrand())
			.price(product.getPrice())
			.inventory(product.getInventory())
			.category(getCategory())
			.build();
	}

}
