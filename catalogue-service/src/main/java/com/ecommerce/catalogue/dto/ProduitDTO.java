package com.ecommerce.catalogue.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProduitDTO {
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @Positive(message = "Le prix doit être positif")
    private Double prix;

    private String description;
    private Integer stock;
}
