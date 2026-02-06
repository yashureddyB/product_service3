package com.akhm.productservice.service.impl;

import com.akhm.productservice.mapper.ProductMapper;
import com.akhm.productservice.repository.ProductEntityRepository;
import com.akhm.productservice.repository.entity.ProductEntity;
import com.akhm.productservice.service.ProductService;
import com.akhm.productservice.service.dto.ProductRequestDTO;
import com.akhm.productservice.service.dto.ProductResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

	private final ProductMapper productMapper;
	private final ProductEntityRepository productEntityRepository;

	public ProductServiceImpl(ProductMapper productMapper, ProductEntityRepository productEntityRepository) {
		this.productMapper = productMapper;
		this.productEntityRepository = productEntityRepository;
	}

	@Override
	public Long insertProduct(ProductRequestDTO productRequestDTO) {

		ProductEntity entity = productMapper.toEntity(productRequestDTO);
		ProductEntity savedEntity = productEntityRepository.save(entity);

		return savedEntity.getProductId();
	}

	@Override
	public ProductResponseDTO getProduct(Long productId) {
		Optional<ProductEntity> optionalProduct =
				productEntityRepository.findById(productId);


		return productMapper.toDto(optionalProduct.get());
	}

	@Override
	public List<ProductResponseDTO> getAllProducts() {
		List<ProductResponseDTO> responseList = new ArrayList<>();
		List<ProductEntity> entities = productEntityRepository.findAll();

		for (ProductEntity entity : entities) {
			responseList.add(productMapper.toDto(entity));
		}

		return responseList;
	}

	@Override
	public void updateProduct(Long productId, ProductRequestDTO productRequestDTO) {
		Optional<ProductEntity> optionalProduct =
				productEntityRepository.findById(productId);


		ProductEntity entity = optionalProduct.get();
		productMapper.updateEntity(entity, productRequestDTO);
		productEntityRepository.save(entity);
	}

	@Override
	public void deleteProduct(Long productId) {
		Optional<ProductEntity> optionalProduct =
				productEntityRepository.findById(productId);


		productEntityRepository.delete(optionalProduct.get());
	}

}
