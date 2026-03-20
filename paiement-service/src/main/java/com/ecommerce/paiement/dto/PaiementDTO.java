package com.ecommerce.paiement.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class PaiementDTO {
    private Long id;
    @NotNull private Long commandeId;
    @Positive private Double montant;
    private String statut;
    private String modePaiement;
    private String datePaiement;
}
