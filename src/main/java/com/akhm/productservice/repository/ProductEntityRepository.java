package com.akhm.productservice.repository;

import com.akhm.productservice.repository.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductEntityRepository extends JpaRepository<ProductEntity,Long> {

}
