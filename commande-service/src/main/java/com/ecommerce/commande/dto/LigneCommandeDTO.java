package com.ecommerce.commande.dto;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneCommandeDTO {
    private Long produitId;
    private String produitNom;
    @Positive private Integer quantite;
    private Double prixUnitaire;
}
