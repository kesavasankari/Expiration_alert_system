package com.expiration_alert.service;

import com.expiration_alert.dto.ProductRequestDto;
import com.expiration_alert.dto.ProductResponseDto;
import com.expiration_alert.entity.Product;
import com.expiration_alert.entity.User;
import com.expiration_alert.exception.InvalidDateException;
import com.expiration_alert.exception.ProductNotFoundException;
import com.expiration_alert.repository.ProductRepository;
import com.expiration_alert.repository.UserRepository;
import com.expiration_alert.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final UserRepository userRepo;

    @Override
    public ResponseEntity<String> addProduct(ProductRequestDto product, String email) {
        LocalDate date = product.expiry_date();
        LocalDate today = LocalDate.now();
        LocalDate maxYear = today.plusYears(2);

        if (date.isBefore(today) || date.isAfter(maxYear))
            throw new InvalidDateException("Date Cannot be in past and cannot exceed after 2 years");
        User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User Not Found!"));
        Product prod = new Product();
        prod.setName(product.name());
        prod.setQuantity(product.quantity());
        prod.setExpiryDate(product.expiry_date());
        prod.setUser(user);
        repo.save(prod);
        return ResponseEntity.ok("Product Saved Successfully!");
    }

    @Override
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getAllProducts(String email) {
        List<Product> products = repo.findByUser_Email(email);

        List<ProductResponseDto> dtoList = products.stream().map(p -> new ProductResponseDto(p.getId(), p.getName(), p.getQuantity(), p.getExpiryDate())).toList();
        ApiResponse<List<ProductResponseDto>> response = new ApiResponse<>();

        if (dtoList.isEmpty()) {
            response.setStatus(HttpStatus.NO_CONTENT.value());
            response.setMessage("No Products Found!");
            response.setData(dtoList);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Members Found");
        response.setData(dtoList);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Override
    public ResponseEntity<ApiResponse<ProductResponseDto>> getProductById(Long id, String email) {
        Product product = repo.findByIdAndUser_Email(id, email).orElseThrow(() -> new ProductNotFoundException("Product Unavailable "));

        ProductResponseDto dto = new ProductResponseDto(product.getId(), product.getName(), product.getQuantity(), product.getExpiryDate());

        ApiResponse<ProductResponseDto> response = new ApiResponse<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Product Found with this ID: " + id);
        response.setData(dto);

        return ResponseEntity.ok(response);


    }

    @Override
    public ResponseEntity<ApiResponse<ProductResponseDto>> updateProduct(Long id, ProductRequestDto product, String email) {
        Product prod = repo.findByIdAndUser_Email(id, email).orElseThrow(() -> new ProductNotFoundException("Product Unavailable With this ID: " + id));

        prod.setName(product.name());
        prod.setQuantity(product.quantity());
        prod.setExpiryDate(product.expiry_date());

        Product savedProd = repo.save(prod);

        ProductResponseDto dto = new ProductResponseDto(savedProd.getId(), savedProd.getName(), savedProd.getQuantity(), savedProd.getExpiryDate());

        ApiResponse<ProductResponseDto> response = new ApiResponse<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Product Updated Successfully");
        response.setData(dto);

        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<String> deleteProduct(Long id, String email) {
        Product exsitingProduct = repo.findByIdAndUser_Email(id, email).orElseThrow(() -> new ProductNotFoundException("product is not found "));

        repo.delete(exsitingProduct);
        return ResponseEntity.ok("product deleted ");

    }

    @Override
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> searchProducts(String name, String email) {

        List<Product> products = repo.findByUser_EmailAndNameContainingIgnoreCase(email, name);

        List<ProductResponseDto> dtos = products.stream().map(dto -> new ProductResponseDto(dto.getId(), dto.getName(), dto.getQuantity(), dto.getExpiryDate())).toList();

        ApiResponse<List<ProductResponseDto>> response = new ApiResponse<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Found: " + name);
        response.setData(dtos);

        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getProductsExpiringTomorrow() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        List<Product> prod = repo.findByExpiryDate(tomorrow);

        List<ProductResponseDto> dtos = prod.stream().map(dto -> new ProductResponseDto(dto.getId(), dto.getName(), dto.getQuantity(), dto.getExpiryDate())).toList();

        ApiResponse<List<ProductResponseDto>> response = new ApiResponse<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Expiring Products List");
        response.setData(dtos);

        return ResponseEntity.ok(response);
    }
}

