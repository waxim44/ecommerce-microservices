package com.ecommerce.catalogue.service;

import com.ecommerce.catalogue.domain.Produit;
import com.ecommerce.catalogue.dto.ProduitDTO;
import com.ecommerce.catalogue.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CatalogueService {

    private final ProduitRepository repository;

    public List<ProduitDTO> getAll() {
        log.info("Fetching all products");
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public ProduitDTO getById(Long id) {
        log.info("Fetching product id={}", id);
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit non trouvé: " + id));
    }

    public List<ProduitDTO> search(String nom) {
        log.info("Searching products by nom={}", nom);
        return repository.findByNomContainingIgnoreCase(nom).stream().map(this::toDTO).toList();
    }

    public ProduitDTO create(ProduitDTO dto) {
        log.info("Creating product: {}", dto.getNom());
        Produit p = toEntity(dto);
        p.setId(null);
        return toDTO(repository.save(p));
    }

    public ProduitDTO update(Long id, ProduitDTO dto) {
        log.info("Updating product id={}", id);
        Produit existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit non trouvé: " + id));
        existing.setNom(dto.getNom());
        existing.setPrix(dto.getPrix());
        existing.setDescription(dto.getDescription());
        existing.setStock(dto.getStock());
        return toDTO(repository.save(existing));
    }

    public void delete(Long id) {
        log.info("Deleting product id={}", id);
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit non trouvé: " + id);
        }
        repository.deleteById(id);
    }

    private ProduitDTO toDTO(Produit p) {
        return new ProduitDTO(p.getId(), p.getNom(), p.getPrix(), p.getDescription(), p.getStock());
    }

    private Produit toEntity(ProduitDTO dto) {
        return new Produit(dto.getId(), dto.getNom(), dto.getPrix(), dto.getDescription(), dto.getStock());
    }
}
