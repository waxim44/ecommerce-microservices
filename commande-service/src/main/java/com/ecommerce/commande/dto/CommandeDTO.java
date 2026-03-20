package com.ecommerce.commande.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommandeDTO {
    private Long id;

    @NotBlank(message = "Le nom du client est obligatoire")
    private String clientNom;

    @Email(message = "Email invalide")
    private String clientEmail;

    private String statut;
    private Double montantTotal;

    @NotEmpty(message = "Au moins une ligne de commande")
    private List<LigneCommandeDTO> lignes;

    private String dateCreation;
}
