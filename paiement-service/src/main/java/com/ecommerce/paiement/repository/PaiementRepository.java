package com.ecommerce.paiement.repository;
import com.ecommerce.paiement.domain.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    Optional<Paiement> findByCommandeId(Long commandeId);
}
