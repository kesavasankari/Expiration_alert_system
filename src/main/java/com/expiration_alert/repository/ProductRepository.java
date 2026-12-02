package com.expiration_alert.repository;

import com.expiration_alert.dto.ProductResponseDto;
import com.expiration_alert.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

//    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByUser_Email(String email);

    Optional<Product> findByIdAndUser_Email(Long id, String email);

    List<Product> findByUser_EmailAndNameContainingIgnoreCase(
            String email, String name);

//    Optional<User> findByUserEmail(String email);

    List<Product> findByExpiryDate(LocalDate expiryDate);


}
