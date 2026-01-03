package com.DailyCodWork.Dream_shops.repository;

import com.DailyCodWork.Dream_shops.model.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ImageRepository extends JpaRepository<Image, Long> {

	@Query("SELECT I from Image I where I.id = :id")
	Image getImageById(@Param("id") Long id);

	String deleteImgById(Long id);

}
