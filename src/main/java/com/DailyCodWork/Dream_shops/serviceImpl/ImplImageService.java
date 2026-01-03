package com.DailyCodWork.Dream_shops.serviceImpl;

import com.DailyCodWork.Dream_shops.exception.ImageNotFoundException;
import com.DailyCodWork.Dream_shops.exception.ProductNotFoundException;
import com.DailyCodWork.Dream_shops.model.Image;
import com.DailyCodWork.Dream_shops.model.Product;
import com.DailyCodWork.Dream_shops.repository.ImageRepository;
import com.DailyCodWork.Dream_shops.repository.ProductRepository;
import com.DailyCodWork.Dream_shops.service.ImageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.sql.Blob;
import java.util.Optional;

@Slf4j
@Service
public class ImplImageService implements ImageService {

	@Autowired
	private ImageRepository imageRepository;

	@Autowired
	private ProductRepository productRepository;

	@Override
	public Image getImageById(Long id) {
		Image img = imageRepository.getImageById(id);
		if (img == null)
			throw new ImageNotFoundException("Image Not Found" + id);
		log.info("Image retrieved successfully");
		return img;
	}

	@Override
	public Image saveImage(MultipartFile file, Long productId) {
		try {
			Product product = productRepository.findById(productId)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with id " + productId));

			Blob blob = new SerialBlob(file.getBytes());

			Image image = new Image();
			image.setFilename(file.getOriginalFilename());
			image.setFiletype(file.getContentType());
			image.setImage(blob);
			image.setProduct(product);
			image.setDowenloadUrl("/images/" + file.getOriginalFilename());

			return imageRepository.save(image);
		}
		catch (Exception e) {
			throw new RuntimeException("Failed to save image: " + e.getMessage());
		}
	}

	@Override
	public Image updateImage(Long ImageId, MultipartFile file) {

		return null;
	}

	@Override
	public String deleteImage(Long id) {
		Optional<Image> image = imageRepository.findById(id);
		if (image.isEmpty()) {
			throw new RuntimeException("Image not found with id " + id);
		}
		imageRepository.delete(image.get());
		return "Image Deleted Successfully";
	}

}
