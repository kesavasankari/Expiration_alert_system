package com.expiration_alert.controller;


import com.expiration_alert.dto.ProductRequestDto;
import com.expiration_alert.dto.ProductResponseDto;
import com.expiration_alert.service.EmailService;
import com.expiration_alert.service.ProductService;
import com.expiration_alert.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final EmailService service;


    @PostMapping("/products")
    public ResponseEntity<String> addProduct(@Valid @RequestBody ProductRequestDto dto, Authentication authentication){
        return productService.addProduct(dto, authentication.getName());

    }
    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getAllProducts(Authentication authentication){
        return productService.getAllProducts(authentication.getName());
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> getProductById(@PathVariable Long id,Authentication authentication){
        return productService.getProductById(id, authentication.getName());
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDto product,Authentication authentication){
        return productService.updateProduct(id,product, authentication.getName());

    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id,Authentication authentication) {
        return productService.deleteProduct(id, authentication.getName());

    }

    @GetMapping("/products/search")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> searchProduct(@RequestParam String name, Authentication authentication){
        return productService.searchProducts(name,authentication.getName());
    }

    @GetMapping("/products/expiry")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> expiryProducts(){
        return productService.getProductsExpiringTomorrow();
    }

}
