package com.expiration_alert.service;

import com.expiration_alert.dto.ProductRequestDto;
import com.expiration_alert.dto.ProductResponseDto;
import com.expiration_alert.entity.Product;
import com.expiration_alert.util.ApiResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductService {
    ResponseEntity<String> addProduct(ProductRequestDto product,String email);

    ResponseEntity<ApiResponse<List<ProductResponseDto>>> getAllProducts(String email);

    ResponseEntity<ApiResponse<ProductResponseDto>> getProductById(Long id,String email);

    ResponseEntity<ApiResponse<ProductResponseDto>> updateProduct(Long id, ProductRequestDto product,String email);

    ResponseEntity<String> deleteProduct(Long id,String email);

    ResponseEntity<ApiResponse<List<ProductResponseDto>>> searchProducts(String name,String email);

    ResponseEntity<ApiResponse<List<ProductResponseDto>>> getProductsExpiringTomorrow();
}
