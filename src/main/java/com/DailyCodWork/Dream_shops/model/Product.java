package com.DailyCodWork.Dream_shops.model;

import com.DailyCodWork.Dream_shops.dto.ProductDto;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "product")
@Entity
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;

	private String name;

	private String description;

	private String brand;

	private Double price;

	private int inventory;

	@JsonBackReference
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinColumn(name = "category_id")
	private Category category;

	@OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
	private List<Image> image;

	public static ProductDto fromEntity(Product dto) {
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
