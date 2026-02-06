package com.akhm.productservice.service;


import com.akhm.productservice.service.dto.ProductRequestDTO;
import com.akhm.productservice.service.dto.ProductResponseDTO;



import java.util.List;

public interface ProductService{

	Long insertProduct(ProductRequestDTO productRequestDTO);

	ProductResponseDTO getProduct(Long productId);

	List<ProductResponseDTO> getAllProducts();

	public void updateProduct(Long productId, ProductRequestDTO productRequestDTO);

	public void deleteProduct(Long productId);

}
