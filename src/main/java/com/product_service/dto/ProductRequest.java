package com.product_service.dto;


import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(

    @NotBlank(message = "Products name is required")
         @Size(max = 150, message = "product name cant exceed 150 character")
    String name,

    @NotBlank(message = "Sku is required")
         @Size(max = 50, message = "Sku cant exceed 150 character")
    String sku,

    @NotBlank(message = "Description is required")
         @Size(max = 1000, message = "Sku cant exceed 150 character")
    String description,

    @NotNull(message = "Price is required")
         @DecimalMin(value ="0.01" ,message = "Sku cant exceed 150 character")
         @Digits(integer = 10,fraction = 2,message = "Price must be up to 10 Integers digits and 2 decimal places ")
    BigDecimal price,

    @NotNull(message = "stockQuality is required")
    @PositiveOrZero(message = "Stock quantity cant be negative ")
    Integer stockQuality



    ) {
}
