package com.ecommerce.paiement.domain;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "paiements") @Data @NoArgsConstructor @AllArgsConstructor
public class Paiement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Long commandeId;
    private Double montant;
    @Enumerated(EnumType.STRING) private StatutPaiement statut = StatutPaiement.EN_ATTENTE;
    private String modePaiement; // CARTE, PAYPAL, VIREMENT
    private LocalDateTime datePaiement = LocalDateTime.now();
}
