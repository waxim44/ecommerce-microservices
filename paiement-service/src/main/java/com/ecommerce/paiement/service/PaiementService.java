package com.ecommerce.paiement.service;
import com.ecommerce.paiement.domain.*;
import com.ecommerce.paiement.dto.PaiementDTO;
import com.ecommerce.paiement.repository.PaiementRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class PaiementService {
    private final PaiementRepository repository;

    public List<PaiementDTO> getAll() { return repository.findAll().stream().map(this::toDTO).toList(); }

    public PaiementDTO getById(Long id) {
        return repository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paiement non trouvé: " + id));
    }

    public PaiementDTO getByCommandeId(Long commandeId) {
        return repository.findByCommandeId(commandeId).map(this::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paiement pour commande " + commandeId + " non trouvé"));
    }

    public PaiementDTO create(PaiementDTO dto) {
        log.info("Processing payment for commande: {}", dto.getCommandeId());
        Paiement p = new Paiement(null, dto.getCommandeId(), dto.getMontant(),
                StatutPaiement.ACCEPTE, dto.getModePaiement(), LocalDateTime.now());
        return toDTO(repository.save(p));
    }

    private PaiementDTO toDTO(Paiement p) {
        return new PaiementDTO(p.getId(), p.getCommandeId(), p.getMontant(),
                p.getStatut().name(), p.getModePaiement(), p.getDatePaiement().toString());
    }
}
