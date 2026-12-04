package com.store.e_commerce_app.repositories;

import com.store.e_commerce_app.entities.Product;
import com.store.e_commerce_app.entities.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProduct_ProductIdOrderByDisplayOrderAsc(Long productId);
    List<ProductImage> findByProduct(Product product);
}
