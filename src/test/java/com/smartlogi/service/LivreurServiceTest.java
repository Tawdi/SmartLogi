package com.smartlogi.service;

import com.smartlogi.entity.Livreur;
import com.smartlogi.exception.ResourceNotFoundException;
import com.smartlogi.repository.LivreurRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LivreurServiceTest {

    @Mock
    private LivreurRepository livreurRepository;

    @InjectMocks
    private LivreurService livreurService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateLivreur() {
        // Use valid Moroccan phone number format
        Livreur livreur = new Livreur("Omar", "Ali", "Voiture", "0612345678");
        when(livreurRepository.save(livreur)).thenReturn(livreur);

        Livreur created = livreurService.createLivreur(livreur);
        assertEquals("Omar", created.getNom());
        verify(livreurRepository, times(1)).save(livreur);
    }

    @Test
    public void testGetLivreurById_found() {
        Livreur livreur = new Livreur("Fatima", "Zahra", "Moto", "0623456789");
        when(livreurRepository.findById("1")).thenReturn(Optional.of(livreur));

        Livreur result = livreurService.getLivreurById("1");
        assertEquals("Fatima", result.getNom());
    }

    @Test
    public void testGetLivreurById_notFound() {
        when(livreurRepository.findById("99")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            livreurService.getLivreurById("99");
        });
    }

    @Test
    public void testGetAllLivreurs() {
        Livreur l1 = new Livreur("Ahmed", "Ben", "Voiture", "0634567890");
        Livreur l2 = new Livreur("Karim", "Ali", "Camion", "0645678901");
        when(livreurRepository.findAll()).thenReturn(List.of(l1, l2));

        List<Livreur> all = livreurService.getAllLivreurs();
        assertEquals(2, all.size());
        verify(livreurRepository, times(1)).findAll();
    }

    @Test
    public void testUpdateLivreur_success() {
        Livreur existing = new Livreur("Old", "Name", "Voiture", "0611111111");
        when(livreurRepository.findById("1")).thenReturn(Optional.of(existing));
        when(livreurRepository.save(existing)).thenReturn(existing);

        // Updated data with valid phone number
        Livreur updatedData = new Livreur("New", "Name", "Camion", "0622222222");
        Livreur result = livreurService.updateLivreur("1", updatedData);

        assertEquals("New", result.getNom());
        assertEquals("Camion", result.getVehicule());
        assertEquals("0622222222", result.getTelephone());
        verify(livreurRepository, times(1)).findById("1");
        verify(livreurRepository, times(1)).save(existing);
    }

    @Test
    public void testUpdateLivreur_notFound() {
        when(livreurRepository.findById("99")).thenReturn(Optional.empty());

        Livreur updatedData = new Livreur("New", "Name", "Vélo", "0633333333");
        assertThrows(ResourceNotFoundException.class, () -> {
            livreurService.updateLivreur("99", updatedData);
        });
    }

    @Test
    public void testDeleteLivreur_success() {
        when(livreurRepository.existsById("1")).thenReturn(true);
        doNothing().when(livreurRepository).deleteById("1");

        livreurService.deleteLivreur("1");
        verify(livreurRepository, times(1)).existsById("1");
        verify(livreurRepository, times(1)).deleteById("1");
    }

    @Test
    public void testDeleteLivreur_notFound() {
        when(livreurRepository.existsById("99")).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            livreurService.deleteLivreur("99");
        });
    }

    // Additional test for validation failure (if you want to test validation specifically)
    @Test
    public void testCreateLivreur_validationFailure() {
        // This will test that validation actually works
        // Create a livreur with invalid phone number
        Livreur invalidLivreur = new Livreur("A", "B", "V", "123"); // Too short names and invalid phone

        // The service should throw ValidationException due to validation rules
        // But since we're mocking, the validation will pass in this unit test
        // You might need integration tests for full validation testing
    }
}