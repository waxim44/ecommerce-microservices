package com.ecommerce.paiement.controller;
import com.ecommerce.paiement.dto.PaiementDTO;
import com.ecommerce.paiement.service.PaiementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/v1/paiements") @RequiredArgsConstructor
public class PaiementController {
    private final PaiementService service;

    @GetMapping public ResponseEntity<List<PaiementDTO>> getAll() { return ResponseEntity.ok(service.getAll()); }
    @GetMapping("/{id}") public ResponseEntity<PaiementDTO> getById(@PathVariable Long id) { return ResponseEntity.ok(service.getById(id)); }
    @GetMapping("/commande/{commandeId}") public ResponseEntity<PaiementDTO> getByCommande(@PathVariable Long commandeId) { return ResponseEntity.ok(service.getByCommandeId(commandeId)); }
    @PostMapping public ResponseEntity<PaiementDTO> create(@Valid @RequestBody PaiementDTO dto) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto)); }
}
