package com.smartlogi.service;

import com.smartlogi.entity.Colis;
import com.smartlogi.entity.Livreur;
import com.smartlogi.exception.ResourceNotFoundException;
import com.smartlogi.exception.ValidationException;
import com.smartlogi.repository.ColisRepository;
import com.smartlogi.repository.LivreurRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ColisServiceTest {

    @Mock
    private ColisRepository colisRepository;

    @Mock
    private LivreurRepository livreurRepository;

    @InjectMocks
    private ColisService colisService;

    private Colis validColis;
    private Livreur validLivreur;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Setup valid livreur
        validLivreur = new Livreur("Omar", "Ali", "Voiture", "0612345678");
        validLivreur.setId(UUID.randomUUID().toString());

        // Setup valid colis
        validColis = new Colis("Ahmed Ben", "123 Rue Principale, Casablanca 20000", 2.5, Colis.Statut.PREPARATION);
        validColis.setId(UUID.randomUUID().toString());
    }

    // Test CRUD Operations

    @Test
    public void testCreateColis_success() {
        when(colisRepository.save(any(Colis.class))).thenReturn(validColis);

        Colis result = colisService.createColis(validColis);

        assertNotNull(result);
        assertEquals("Ahmed Ben", result.getDestinataire());
        assertEquals(Colis.Statut.PREPARATION, result.getStatut());
        verify(colisRepository, times(1)).save(validColis);
    }

    @Test
    public void testCreateColis_validationFailure() {
        // Create invalid colis with short address
        Colis invalidColis = new Colis("A", "Rue", 0.0, Colis.Statut.PREPARATION);

        assertThrows(ValidationException.class, () -> {
            colisService.createColis(invalidColis);
        });
        verify(colisRepository, never()).save(any(Colis.class));
    }

    @Test
    public void testGetColisById_found() {
        when(colisRepository.findById(validColis.getId())).thenReturn(Optional.of(validColis));

        Colis result = colisService.getColisById(validColis.getId());

        assertNotNull(result);
        assertEquals(validColis.getId(), result.getId());
        assertEquals("Ahmed Ben", result.getDestinataire());
        verify(colisRepository, times(1)).findById(validColis.getId());
    }

    @Test
    public void testGetColisById_notFound() {
        String nonExistentId = UUID.randomUUID().toString();
        when(colisRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            colisService.getColisById(nonExistentId);
        });
        verify(colisRepository, times(1)).findById(nonExistentId);
    }

    @Test
    public void testGetAllColis() {
        Colis colis1 = new Colis("Dest1", "Adresse 1, Ville", 1.0, Colis.Statut.PREPARATION);
        Colis colis2 = new Colis("Dest2", "Adresse 2, Ville", 2.0, Colis.Statut.EN_TRANSIT);
        List<Colis> colisList = Arrays.asList(colis1, colis2);

        when(colisRepository.findAll()).thenReturn(colisList);

        List<Colis> result = colisService.getAllColis();

        assertEquals(2, result.size());
        verify(colisRepository, times(1)).findAll();
    }

    @Test
    public void testUpdateColis_success() {
        Colis existingColis = new Colis("Old Dest", "Old Address", 1.0, Colis.Statut.PREPARATION);
        existingColis.setId(validColis.getId());

        Colis updatedData = new Colis("New Dest", "New Address, City", 3.0, Colis.Statut.EN_TRANSIT);

        when(colisRepository.findById(validColis.getId())).thenReturn(Optional.of(existingColis));
        when(colisRepository.save(existingColis)).thenReturn(existingColis);

        Colis result = colisService.updateColis(validColis.getId(), updatedData);

        assertEquals("New Dest", result.getDestinataire());
        assertEquals("New Address, City", result.getAdresse());
        assertEquals(3.0, result.getPoids());
        assertEquals(Colis.Statut.EN_TRANSIT, result.getStatut());
        verify(colisRepository, times(1)).findById(validColis.getId());
        verify(colisRepository, times(1)).save(existingColis);
    }

    @Test
    public void testUpdateColis_notFound() {
        String nonExistentId = UUID.randomUUID().toString();
        when(colisRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            colisService.updateColis(nonExistentId, validColis);
        });
        verify(colisRepository, times(1)).findById(nonExistentId);
        verify(colisRepository, never()).save(any(Colis.class));
    }

    @Test
    public void testUpdateColis_validationFailure() {
        Colis existingColis = new Colis("Old Dest", "Old Address", 1.0, Colis.Statut.PREPARATION);
        existingColis.setId(validColis.getId());

        // Invalid update data
        Colis invalidUpdate = new Colis("A", "Rue", 0.0, Colis.Statut.PREPARATION);

        when(colisRepository.findById(validColis.getId())).thenReturn(Optional.of(existingColis));

        assertThrows(ValidationException.class, () -> {
            colisService.updateColis(validColis.getId(), invalidUpdate);
        });
        verify(colisRepository, times(1)).findById(validColis.getId());
        verify(colisRepository, never()).save(any(Colis.class));
    }

    @Test
    public void testDeleteColis_success() {
        when(colisRepository.existsById(validColis.getId())).thenReturn(true);
        doNothing().when(colisRepository).deleteById(validColis.getId());

        colisService.deleteColis(validColis.getId());

        verify(colisRepository, times(1)).existsById(validColis.getId());
        verify(colisRepository, times(1)).deleteById(validColis.getId());
    }

    @Test
    public void testDeleteColis_notFound() {
        String nonExistentId = UUID.randomUUID().toString();
        when(colisRepository.existsById(nonExistentId)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            colisService.deleteColis(nonExistentId);
        });
        verify(colisRepository, times(1)).existsById(nonExistentId);
        verify(colisRepository, never()).deleteById(anyString());
    }

    // Test Assignment Operations

    @Test
    public void testAssignColisToLivreur_success() {
        Colis unassignedColis = new Colis("Dest", "Address", 1.0, Colis.Statut.PREPARATION);
        unassignedColis.setId(UUID.randomUUID().toString());

        when(colisRepository.findById(unassignedColis.getId())).thenReturn(Optional.of(unassignedColis));
        when(livreurRepository.findById(validLivreur.getId())).thenReturn(Optional.of(validLivreur));
        when(colisRepository.save(unassignedColis)).thenReturn(unassignedColis);

        Colis result = colisService.assignColisToLivreur(unassignedColis.getId(), validLivreur.getId());

        assertNotNull(result.getLivreur());
        assertEquals(validLivreur.getId(), result.getLivreur().getId());
        verify(colisRepository, times(1)).findById(unassignedColis.getId());
        verify(livreurRepository, times(1)).findById(validLivreur.getId());
        verify(colisRepository, times(1)).save(unassignedColis);
    }

    @Test
    public void testAssignColisToLivreur_colisNotFound() {
        String nonExistentColisId = UUID.randomUUID().toString();
        when(colisRepository.findById(nonExistentColisId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            colisService.assignColisToLivreur(nonExistentColisId, validLivreur.getId());
        });
        verify(colisRepository, times(1)).findById(nonExistentColisId);
        verify(livreurRepository, never()).findById(anyString());
    }

    @Test
    public void testAssignColisToLivreur_livreurNotFound() {
        when(colisRepository.findById(validColis.getId())).thenReturn(Optional.of(validColis));
        when(livreurRepository.findById(validLivreur.getId())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            colisService.assignColisToLivreur(validColis.getId(), validLivreur.getId());
        });
        verify(colisRepository, times(1)).findById(validColis.getId());
        verify(livreurRepository, times(1)).findById(validLivreur.getId());
        verify(colisRepository, never()).save(any(Colis.class));
    }

    // Test Status Operations

    @Test
    public void testUpdateColisStatus_success() {
        Colis colis = new Colis("Dest", "Address", 1.0, Colis.Statut.PREPARATION);
        colis.setId(UUID.randomUUID().toString());

        when(colisRepository.findById(colis.getId())).thenReturn(Optional.of(colis));
        when(colisRepository.save(colis)).thenReturn(colis);

        Colis result = colisService.updateColisStatus(colis.getId(), Colis.Statut.LIVRE);

        assertEquals(Colis.Statut.LIVRE, result.getStatut());
        verify(colisRepository, times(1)).findById(colis.getId());
        verify(colisRepository, times(1)).save(colis);
    }

    @Test
    public void testUpdateColisStatus_colisNotFound() {
        String nonExistentId = UUID.randomUUID().toString();
        when(colisRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            colisService.updateColisStatus(nonExistentId, Colis.Statut.LIVRE);
        });
        verify(colisRepository, times(1)).findById(nonExistentId);
        verify(colisRepository, never()).save(any(Colis.class));
    }

    // Test Query Operations

    @Test
    public void testGetColisByLivreurId_success() {
        Colis colis1 = new Colis("Dest1", "Address 1", 1.0, Colis.Statut.PREPARATION, validLivreur);
        Colis colis2 = new Colis("Dest2", "Address 2", 2.0, Colis.Statut.EN_TRANSIT, validLivreur);
        List<Colis> colisList = Arrays.asList(colis1, colis2);

        when(livreurRepository.existsById(validLivreur.getId())).thenReturn(true);
        when(colisRepository.findByLivreurId(validLivreur.getId())).thenReturn(colisList);

        List<Colis> result = colisService.getColisByLivreurId(validLivreur.getId());

        assertEquals(2, result.size());
        verify(livreurRepository, times(1)).existsById(validLivreur.getId());
        verify(colisRepository, times(1)).findByLivreurId(validLivreur.getId());
    }

    @Test
    public void testGetColisByLivreurId_livreurNotFound() {
        String nonExistentLivreurId = UUID.randomUUID().toString();
        when(livreurRepository.existsById(nonExistentLivreurId)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            colisService.getColisByLivreurId(nonExistentLivreurId);
        });
        verify(livreurRepository, times(1)).existsById(nonExistentLivreurId);
        verify(colisRepository, never()).findByLivreurId(anyString());
    }

    @Test
    public void testGetColisByLivreurId_emptyList() {
        when(livreurRepository.existsById(validLivreur.getId())).thenReturn(true);
        when(colisRepository.findByLivreurId(validLivreur.getId())).thenReturn(Arrays.asList());

        List<Colis> result = colisService.getColisByLivreurId(validLivreur.getId());

        assertTrue(result.isEmpty());
        verify(livreurRepository, times(1)).existsById(validLivreur.getId());
        verify(colisRepository, times(1)).findByLivreurId(validLivreur.getId());
    }
}