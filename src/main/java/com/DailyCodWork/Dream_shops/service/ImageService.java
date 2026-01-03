package com.DailyCodWork.Dream_shops.service;

import com.DailyCodWork.Dream_shops.model.Image;
import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

	Image getImageById(Long id);

	Image saveImage(MultipartFile file, Long ProductId);

	Image updateImage(Long ImageId, MultipartFile file);

	String deleteImage(Long Id);

}
