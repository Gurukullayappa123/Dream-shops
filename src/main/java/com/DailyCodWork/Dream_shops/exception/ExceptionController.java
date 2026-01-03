package com.DailyCodWork.Dream_shops.exception;

import jakarta.validation.ValidationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class ExceptionController {

	@ExceptionHandler({ ProductNotFoundException.class })
	public final ResponseEntity<BaseResponse<?>> handleInvalidRequestException(Exception ex) {
		return ResponseEntity.badRequest()
			.body(BaseResponse.builder()
				.success(false)
				.failure(ErrorMap.MISSING_REQUEST_PARAMETERS.createWsError(ex.getMessage()))
				.build());
	}

	@ExceptionHandler({ CategoryNotFoundException.class })
	public final ResponseEntity<BaseResponse<?>> handleCategoryNotFoundException(Exception e) {
		return ResponseEntity.badRequest()
			.body(BaseResponse.builder()
				.success(false)
				.failure(ErrorMap.InValid_CategoryID.createWsError(e.getMessage()))
				.build());
	}

	@ExceptionHandler({ CategoriesNotfoundException.class })
	public final ResponseEntity<BaseResponse<?>> handleCategoriesNotFoundException(Exception e) {
		return ResponseEntity.badRequest()
			.body(BaseResponse.builder()
				.success(false)
				.failure(ErrorMap.Categories_Not_Found.createWsError(e.getMessage()))
				.build());

	}

	@ExceptionHandler({ InValidCategoryDetails.class })
	public final ResponseEntity<BaseResponse<?>> handleInValidCategoryDetails(Exception e) {

		return ResponseEntity.badRequest()
			.body(BaseResponse.builder()
				.success(false)
				.failure(ErrorMap.InValid_CategoryDetails.createWsError(e.getMessage()))
				.build());

	}

	@ExceptionHandler({ ImageNotFoundException.class })
	public final ResponseEntity<BaseResponse<?>> ImageNotFound(Exception e) {

		return ResponseEntity.badRequest()
			.body(BaseResponse.builder()
				.success(false)
				.failure(ErrorMap.Image_Not_Found.createWsError(e.getMessage()))
				.build());
	}

}
