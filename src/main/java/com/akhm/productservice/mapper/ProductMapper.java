package com.akhm.productservice.mapper;

import org.springframework.stereotype.Component;

import com.akhm.productservice.repository.entity.ProductEntity;
import com.akhm.productservice.service.dto.ProductRequestDTO;
import com.akhm.productservice.service.dto.ProductResponseDTO;

@Component
public class ProductMapper {

	public ProductEntity toEntity(ProductRequestDTO productRequestDTO) {

		ProductEntity productEntity = null;

		if (productRequestDTO != null) {
			productEntity = new ProductEntity();

			productEntity.setSubCategoryId(productRequestDTO.getSubCategoryId());
			productEntity.setProductName(productRequestDTO.getProductName());
			productEntity.setProductBarcode(productRequestDTO.getProductBarcode());
			productEntity.setProductDimension(productRequestDTO.getProductDimension());
			productEntity.setProductDescription(productRequestDTO.getProductDescription());
			productEntity.setStatus(productRequestDTO.getStatus());
		}

		return productEntity;
	}

	public ProductResponseDTO toDto(ProductEntity productEntity) {

		ProductResponseDTO productResponseDTO = null;

		if (productEntity != null) {
			productResponseDTO = new ProductResponseDTO();
			productResponseDTO.setProductId(productEntity.getProductId());
			productResponseDTO.setSubCategoryId(productEntity.getSubCategoryId());
			productResponseDTO.setProductName(productEntity.getProductName());
			productResponseDTO.setProductBarcode(productEntity.getProductBarcode());
			productResponseDTO.setProductDimension(productEntity.getProductDimension());
			productResponseDTO.setProductDescription(productEntity.getProductDescription());
			productResponseDTO.setStatus(productEntity.getStatus());
			productResponseDTO.setCreatedAt(productEntity.getCreatedAt());
			productResponseDTO.setUpdatedAt(productEntity.getUpdatedAt());
		}

		return productResponseDTO;
	}

	public void updateEntity(ProductEntity productEntity,
			ProductRequestDTO productRequestDTO) {

		if (productEntity != null && productRequestDTO != null) {

			productEntity.setSubCategoryId(productRequestDTO.getSubCategoryId());
			productEntity.setProductName(productRequestDTO.getProductName());
			productEntity.setProductBarcode(productRequestDTO.getProductBarcode());
			productEntity.setProductDimension(productRequestDTO.getProductDimension());
			productEntity.setProductDescription(productRequestDTO.getProductDescription());
			productEntity.setStatus(productRequestDTO.getStatus());
		}
	}
}

