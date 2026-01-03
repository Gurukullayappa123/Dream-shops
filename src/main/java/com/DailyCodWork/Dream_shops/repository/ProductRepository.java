package com.DailyCodWork.Dream_shops.repository;

import com.DailyCodWork.Dream_shops.model.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

	@Modifying
	@Transactional
	@Query("DELETE FROM Product p WHERE p.id = :productID")
	void deleteWithProductID(@Param("productID") Long productID);

	@Query("SELECT p FROM Product p where p.name = :productName")
	List<Product> fetchProductByName(@Param("productName") String productName);

	@Query("SELECT p FROM Product p where p.category.id=:categoryId AND p.brand=:brandName")
	List<Product> fetchByCategoryidAndBrand(@Param("categoryId") Long categoryId, @Param("brandName") String brandName);

}
