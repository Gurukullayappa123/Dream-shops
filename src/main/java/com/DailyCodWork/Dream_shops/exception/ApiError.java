package com.DailyCodWork.Dream_shops.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiError {

	private Long errorId;

	private String errorCode;

	private String description;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String debugMessage;

}
