package com.DailyCodWork.Dream_shops.request;

import com.DailyCodWork.Dream_shops.dto.ProductDto;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UpdateProductRequest {

	private Long Id;

	private String name;

	private String description;

	private String brand;

	private Double price;

	private int inventory;

	public ProductDto ToDto(UpdateProductRequest dto) {
		if (dto == null)
			return null;
		return ProductDto.builder()
			.Id(dto.getId())
			.name(dto.getName())
			.description(dto.getDescription())
			.brand(dto.getBrand())
			.price(dto.getPrice())
			.inventory(dto.getInventory())
			.build();

	}

}