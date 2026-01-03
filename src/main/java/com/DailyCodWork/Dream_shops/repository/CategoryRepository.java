package com.DailyCodWork.Dream_shops.repository;

import com.DailyCodWork.Dream_shops.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

	@Query("SELECT C FROM Category C where C.name= :categoryName")
	List<Category> findByName(@Param("categoryName") String categoryName);

}
