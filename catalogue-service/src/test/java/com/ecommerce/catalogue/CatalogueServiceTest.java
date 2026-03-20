package com.ecommerce.catalogue;

import com.ecommerce.catalogue.domain.Produit;
import com.ecommerce.catalogue.dto.ProduitDTO;
import com.ecommerce.catalogue.repository.ProduitRepository;
import com.ecommerce.catalogue.service.CatalogueService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CatalogueServiceTest {

    @Mock
    private ProduitRepository repository;

    @InjectMocks
    private CatalogueService service;

    @Test
    void getAll_shouldReturnAllProducts() {
        when(repository.findAll()).thenReturn(List.of(
                new Produit(1L, "Laptop", 999.99, "PC portable", 10),
                new Produit(2L, "Phone", 699.99, "Smartphone", 25)
        ));

        List<ProduitDTO> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getNom());
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_shouldReturnProduct() {
        when(repository.findById(1L)).thenReturn(Optional.of(
                new Produit(1L, "Laptop", 999.99, "PC portable", 10)
        ));

        ProduitDTO result = service.getById(1L);

        assertEquals("Laptop", result.getNom());
        assertEquals(999.99, result.getPrix());
    }

    @Test
    void create_shouldSaveAndReturn() {
        ProduitDTO dto = new ProduitDTO(null, "Tablet", 499.99, "Tablette", 15);
        when(repository.save(any())).thenReturn(new Produit(3L, "Tablet", 499.99, "Tablette", 15));

        ProduitDTO result = service.create(dto);

        assertNotNull(result.getId());
        assertEquals("Tablet", result.getNom());
    }
}
