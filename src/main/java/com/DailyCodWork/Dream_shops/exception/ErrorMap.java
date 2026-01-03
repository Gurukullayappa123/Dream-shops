// src/main/java/com/DailyCodWork/Dream_shops/exception/ErrorMap.java
package com.DailyCodWork.Dream_shops.exception;

import org.springframework.http.HttpStatus;

public enum ErrorMap {

	MISSING_REQUEST_PARAMETERS(ProductNotFoundException.class, HttpStatus.BAD_REQUEST,
			"ERROR_MISSING_REQUEST_PARAMETERS", 103L, "Error Missing Request Parameters"),
	InValid_CategoryID(CategoryNotFoundException.class, HttpStatus.BAD_REQUEST, "InValid_CategoryId", 100L, "error"),
	Categories_Not_Found(CategoriesNotfoundException.class, HttpStatus.BAD_REQUEST, "Categories_Not_Found", 101L,
			"No categories found"),
	InValid_CategoryDetails(InValidCategoryDetails.class, HttpStatus.BAD_REQUEST, "InValid_CategoryDetails", 102L,
			"Invalid category details provided"),
	Image_Not_Found(ImageNotFoundException.class, HttpStatus.NOT_FOUND, "image Not Found", 100L,
			"provided ImageID is In valid");

	private final Class<? extends Exception> exceptionClass;

	private final HttpStatus httpStatus;

	private final Long errorId;

	private final String errorCode;

	private final String description;

	ErrorMap(Class<? extends Exception> exceptionClass, HttpStatus httpStatus, String errorCode, long errorId,
			String description) {
		this.exceptionClass = exceptionClass;
		this.httpStatus = httpStatus;
		this.errorId = errorId;
		this.errorCode = errorCode;
		this.description = description;
	}

	public ApiError createWsError(String debugMessage) {
		return ApiError.builder()
			.errorId(this.errorId)
			.errorCode(this.errorCode)
			.description(this.description)
			.debugMessage(debugMessage)
			.build();
	}

}
