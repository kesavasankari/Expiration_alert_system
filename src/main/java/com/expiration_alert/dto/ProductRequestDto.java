package com.expiration_alert.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;


public record ProductRequestDto(

        @Size(min = 3, max = 50)
        @Pattern(regexp = "^[a-zA-Z]+(?: [a-zA-Z]+){0,2}$",message = "Only letters and spaces allowed")
        String name,
        @Min(1)
        @Max(999)
        int quantity,
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate expiry_date
) {
}
