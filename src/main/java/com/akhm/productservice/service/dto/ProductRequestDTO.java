package com.akhm.productservice.service.dto;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class ProductRequestDTO implements Serializable {

	private static final long serialVersionUID = 1L;


	private Long subCategoryId;
	private String productName;
	private String productBarcode;
	private String productDimension;
	private String productDescription;
	private String status;
}
