package com.shopsphere.app.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {



        private Long id;

        @NotNull
        @Size(min = 2, max = 100)
        private String name;

        @NotNull
        @Positive
        private Double price;      // ← only change this

        @Min(0)
        private Integer stock;

        private String category;
    }
