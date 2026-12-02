package com.expiration_alert.schedular;

import com.expiration_alert.service.ExpiryNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ExpiryScheduler {

    private final ExpiryNotificationService service;

    @Scheduled(
            cron = "0 49 14 * * *",
            zone = "Asia/Kolkata"
    )
    public void checkProductExpiry(){
        System.out.println("Started");
        service.sendNotificationExpiry();
        System.out.println("Completed");
    }
}
