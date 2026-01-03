package com.DailyCodWork.Dream_shops.controller;

import com.DailyCodWork.Dream_shops.exception.BaseResponse;
import com.DailyCodWork.Dream_shops.model.Image;
import com.DailyCodWork.Dream_shops.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/v1/images")
public class ImageController {

	@Autowired
	private ImageService imageService;

	@GetMapping("/{id}")
	public ResponseEntity<BaseResponse<Image>> getImageById(@PathVariable Long id) {
		Image img = imageService.getImageById(id);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<Image>builder().success(true).response(img).build());

	}

	@PostMapping
	public ResponseEntity<BaseResponse<Image>> saveImage(@RequestParam("file") MultipartFile file,
			@RequestParam("productId") Long productId) {
		Image savedImage = imageService.saveImage(file, productId);
		return ResponseEntity.status(HttpStatus.OK)
			.body(BaseResponse.<Image>builder().success(true).response(savedImage).build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<BaseResponse<String>> deleteImage(@PathVariable Long id) {
		try {
			String msg = imageService.deleteImage(id);
			return ResponseEntity.status(HttpStatus.OK)
				.body(BaseResponse.<String>builder().success(true).response(msg).build());
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(BaseResponse.<String>builder()
					.success(false)
					.response("Image deletion failed: " + e.getMessage())
					.build());
		}
	}

}
