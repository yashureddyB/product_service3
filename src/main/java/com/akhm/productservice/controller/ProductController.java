package com.akhm.productservice.controller;

import com.akhm.productservice.service.ProductService;
import com.akhm.productservice.service.dto.CommonResponseDTO;
import com.akhm.productservice.service.dto.ProductRequestDTO;
import com.akhm.productservice.service.dto.ProductResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping
	public ResponseEntity<CommonResponseDTO<Long>> saveProduct(
			@RequestBody ProductRequestDTO productRequestDTO) {

		Long productId = productService.insertProduct(productRequestDTO);


			CommonResponseDTO<Long> responseBody =
					CommonResponseDTO.<Long>builder()
							.success(true)
							.message("product details are successfully inserted")
							.statusCode(HttpStatus.CREATED.value())
							.data(productId)
							.timestamp(LocalDateTime.now())
							.build();

			return new ResponseEntity<>(responseBody, HttpStatus.CREATED);



	}

	@GetMapping("/{productId}")
	public ResponseEntity<CommonResponseDTO<ProductResponseDTO>> getProduct(
			@PathVariable("productId") Long productId) {

		ProductResponseDTO productResponseDTO =
				productService.getProduct(productId);

		CommonResponseDTO<ProductResponseDTO> responseBody =
				CommonResponseDTO.<ProductResponseDTO>builder()
						.success(true)
						.message("product details are successfully fetched")
						.statusCode(HttpStatus.OK.value())
						.data(productResponseDTO)
						.timestamp(LocalDateTime.now())
						.build();

		return new ResponseEntity<>(responseBody, HttpStatus.OK);
	}

	@GetMapping
	public ResponseEntity<CommonResponseDTO<List<ProductResponseDTO>>> getAllProducts() {

		List<ProductResponseDTO> products =
				productService.getAllProducts();

		CommonResponseDTO<List<ProductResponseDTO>> responseBody =
				CommonResponseDTO.<List<ProductResponseDTO>>builder()
						.success(true)
						.message("product details are successfully fetched")
						.statusCode(HttpStatus.OK.value())
						.data(products)
						.timestamp(LocalDateTime.now())
						.build();

		return new ResponseEntity<>(responseBody, HttpStatus.OK);
	}

	@PutMapping("/{productId}")
	public ResponseEntity<CommonResponseDTO<Void>> updateProduct(
			@PathVariable("productId") Long productId,
			@RequestBody ProductRequestDTO productRequestDTO) {

		productService.updateProduct(productId, productRequestDTO);

		CommonResponseDTO<Void> responseBody =
				CommonResponseDTO.<Void>builder()
						.success(true)
						.message("product details are successfully updated")
						.statusCode(HttpStatus.NO_CONTENT.value())
						.timestamp(LocalDateTime.now())
						.build();

		return new ResponseEntity<>(responseBody, HttpStatus.NO_CONTENT);
	}

	@DeleteMapping
	public ResponseEntity<CommonResponseDTO<Void>> deleteProduct(
			@RequestParam("productId") Long productId) {

		productService.deleteProduct(productId);

		CommonResponseDTO<Void> responseBody =
				CommonResponseDTO.<Void>builder()
						.success(true)
						.message("product details are successfully deleted")
						.statusCode(HttpStatus.NO_CONTENT.value())
						.timestamp(LocalDateTime.now())
						.build();

		return new ResponseEntity<>(responseBody, HttpStatus.NO_CONTENT);
	}
}
