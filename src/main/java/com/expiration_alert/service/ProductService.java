package com.expiration_alert.service;

import com.expiration_alert.dto.ProductRequestDto;
import com.expiration_alert.dto.ProductResponseDto;
import com.expiration_alert.entity.Product;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductService {
    ResponseEntity<String> addProduct(ProductRequestDto product,String email);

    ResponseEntity<List<ProductResponseDto>> getAllProducts(String email);

    ResponseEntity<ProductResponseDto> getProductById(Long id,String email);

    ResponseEntity<ProductResponseDto> updateProduct(Long id, ProductRequestDto product,String email);

    ResponseEntity<String> deleteProduct(Long id,String email);

    ResponseEntity<List<ProductResponseDto>> searchProducts(String name,String email);

    ResponseEntity<List<ProductResponseDto>> getProductsExpiringTomorrow();
}
