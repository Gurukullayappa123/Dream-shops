package com.DailyCodWork.Dream_shops.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaseResponse<T> {

	private boolean success;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private T response;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private ApiError failure;

}
