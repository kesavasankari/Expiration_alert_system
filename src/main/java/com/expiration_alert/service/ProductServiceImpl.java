package com.expiration_alert.service;
import com.expiration_alert.dto.ProductRequestDto;
import com.expiration_alert.dto.ProductResponseDto;
import com.expiration_alert.entity.Product;
import com.expiration_alert.entity.User;
import com.expiration_alert.repository.ProductRepository;
import com.expiration_alert.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

  private final ProductRepository repo;
  private final UserRepository userRepo;

    @Override
    public ResponseEntity<String> addProduct( ProductRequestDto product,String email) {
        User user= userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("User Not Found!"));
       Product prod=new Product();
       prod.setName(product.name());
       prod.setQuantity(product.quantity());
       prod.setExpiryDate(product.expiry_date());
       prod.setUser(user);
       repo.save(prod);
       return ResponseEntity.ok("Product Saved Successfully!");
    }

    @Override
    public ResponseEntity<List<ProductResponseDto>> getAllProducts(String email) {
       List<Product> products=repo.findByUser_Email(email);

       List<ProductResponseDto> dtoList = products.stream()
               .map(p -> new ProductResponseDto(
                       p.getId(),
                       p.getName(),
                       p.getQuantity(),
                       p.getExpiryDate()
               ))
               .toList();
       return ResponseEntity.ok(dtoList);
    }

    @Override
    public ResponseEntity<ProductResponseDto> getProductById(Long id,String email) {
      Product product = repo.findByIdAndUser_Email(id,email)
              .orElseThrow(()-> new RuntimeException("Product Unavailable "));

       ProductResponseDto response= new ProductResponseDto(product.getId(), product.getName(), product.getQuantity(),product.getExpiryDate());

       return ResponseEntity.ok(response);


    }

    @Override
    public ResponseEntity<ProductResponseDto> updateProduct(Long id, ProductRequestDto product,String email) {
       Product prod= repo.findByIdAndUser_Email(id,email)
               .orElseThrow(()-> new RuntimeException("Product Unavailable With this ID: "+id));

       prod.setName(product.name());
       prod.setQuantity(product.quantity());
       prod.setExpiryDate(product.expiry_date());

     Product savedProd=  repo.save(prod);

     ProductResponseDto response=new ProductResponseDto(savedProd.getId(), savedProd.getName(), savedProd.getQuantity(), savedProd.getExpiryDate());

     return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<String> deleteProduct(Long id,String email) {
        Product exsitingProduct = repo.findByIdAndUser_Email(id,email)
                .orElseThrow(()->
                        new RuntimeException("product is not found "));

        repo.delete(exsitingProduct);
        return ResponseEntity.ok("product deleted ");

    }

    @Override
    public ResponseEntity<List<ProductResponseDto>> searchProducts(String name,String email) {
//        return ResponseEntity.ok( repo.findByNameContainingIgnoreCase(name));

        List<Product> products= repo.findByUser_EmailAndNameContainingIgnoreCase(email,name);

        List<ProductResponseDto> response=products.stream().map(
            dto->new ProductResponseDto(
                    dto.getId(), dto.getName(), dto.getQuantity(), dto.getExpiryDate()
            )
        ).toList();

        return ResponseEntity.ok(response);
    }

    public ResponseEntity<List<ProductResponseDto>> getProductsExpiringTomorrow(){
        LocalDate tomorrow=LocalDate.now().plusDays(1);
        List<Product> prod= repo.findByExpiryDate(tomorrow);

        List<ProductResponseDto> response= prod.stream()
                .map(dto-> new ProductResponseDto(dto.getId(), dto.getName(),dto.getQuantity(),dto.getExpiryDate())).toList();

        return ResponseEntity.ok().body(response);
    }
}

