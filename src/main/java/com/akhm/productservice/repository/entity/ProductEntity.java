package com.akhm.productservice.repository.entity;


import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "PRODUCT_TL")
@Setter
@Getter
public class ProductEntity  extends ProductBaseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "PRODUCT_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productId;

	@Column(name = "SUB_CATEGORY_ID", nullable = false)
	private Long subCategoryId;

	@Column(name = "PRODUCT_NAME", length = 150, nullable = false)
	private String productName;

	@Column(name = "PRODUCT_BARCODE", length = 100, unique = true)
	private String productBarcode;

	@Column(name = "PRODUCT_DIMENSION", length = 100)
	private String productDimension;

	@Column(name = "PRODUCT_DESCRIPTION", length = 255)
	private String productDescription;


}
