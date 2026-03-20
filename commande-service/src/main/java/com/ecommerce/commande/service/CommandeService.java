package com.ecommerce.commande.service;

import com.ecommerce.commande.client.CatalogueClient;
import com.ecommerce.commande.domain.Commande;
import com.ecommerce.commande.domain.LigneCommande;
import com.ecommerce.commande.domain.StatutCommande;
import com.ecommerce.commande.dto.*;
import com.ecommerce.commande.repository.CommandeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommandeService {

    private final CommandeRepository repository;
    private final CatalogueClient catalogueClient;

    public List<CommandeDTO> getAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public CommandeDTO getById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande non trouvée: " + id));
    }

    public CommandeDTO create(CommandeDTO dto) {
        log.info("Creating order for client: {}", dto.getClientNom());
        Commande commande = new Commande();
        commande.setClientNom(dto.getClientNom());
        commande.setClientEmail(dto.getClientEmail());
        commande.setStatut(StatutCommande.EN_ATTENTE);
        commande.setDateCreation(LocalDateTime.now());

        List<LigneCommande> lignes = new ArrayList<>();
        double total = 0;

        for (LigneCommandeDTO ligneDTO : dto.getLignes()) {
            // Appel Feign vers catalogue-service
            ProduitDTO produit = catalogueClient.getProduit(ligneDTO.getProduitId());
            LigneCommande ligne = new LigneCommande();
            ligne.setProduitId(produit.getId());
            ligne.setProduitNom(produit.getNom());
            ligne.setQuantite(ligneDTO.getQuantite());
            ligne.setPrixUnitaire(produit.getPrix());
            lignes.add(ligne);
            total += produit.getPrix() * ligneDTO.getQuantite();
        }

        commande.setLignes(lignes);
        commande.setMontantTotal(total);
        return toDTO(repository.save(commande));
    }

    private CommandeDTO toDTO(Commande c) {
        List<LigneCommandeDTO> lignes = c.getLignes().stream()
                .map(l -> new LigneCommandeDTO(l.getProduitId(), l.getProduitNom(), l.getQuantite(), l.getPrixUnitaire()))
                .toList();
        return new CommandeDTO(c.getId(), c.getClientNom(), c.getClientEmail(),
                c.getStatut().name(), c.getMontantTotal(), lignes, c.getDateCreation().toString());
    }
}
