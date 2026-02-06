package com.akhm.productservice.service.dto;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class CommonResponseDTO<T> {

	private boolean success;
	private int statusCode;
	private String message;
	private T data;
	private LocalDateTime timestamp;
}
