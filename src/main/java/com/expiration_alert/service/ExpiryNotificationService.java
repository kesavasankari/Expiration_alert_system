package com.expiration_alert.service;

import com.expiration_alert.dto.ProductResponseDto;
import com.expiration_alert.entity.Product;
import com.expiration_alert.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpiryNotificationService {

    private final ProductRepository repo;
    private final EmailService service;

@Transactional
    public void sendNotificationExpiry() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        List<Product> products = repo.findByExpiryDate(tomorrow);

        for (Product prod : products) {

            ProductResponseDto dto = new ProductResponseDto(prod.getId(), prod.getName(), prod.getQuantity(), prod.getExpiryDate());

            String ownerEmail = prod.getUser().getEmail();
            String subject = "Product Expiry Alert - " + dto.name();

            String body =
                    "Hello,\n\n" +
                            "This is a reminder that your product will expire tomorrow.\n\n" +
                            "Product Details:\n" +
                            "Product Name: " + dto.name() + "\n" +
                            "Quantity: " + dto.quantity() + "\n" +
                            "Expiry Date: " + dto.expiryDate() + "\n\n" +
                            "Please take the necessary action.\n\n" +
                            "Regards,\n" +
                            "Expiry Management System";

            service.sendExpiryNotification(ownerEmail,subject,body);

        }

    }

}
