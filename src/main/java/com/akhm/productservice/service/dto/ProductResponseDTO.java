package com.akhm.productservice.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
public class ProductResponseDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long productId;

	private Long subCategoryId;

	private String productName;

	private String productBarcode;

	private String productDimension;

	private String productDescription;

	private String status;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;
}

