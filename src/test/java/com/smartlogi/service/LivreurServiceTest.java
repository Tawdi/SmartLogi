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
        Livreur livreur = new Livreur("Omar", "Ali", "V1", "3333333");
        when(livreurRepository.save(livreur)).thenReturn(livreur);

        Livreur created = livreurService.createLivreur(livreur);
        assertEquals("Omar", created.getNom());
        verify(livreurRepository, times(1)).save(livreur);
    }

    @Test
    public void testGetLivreurById_found() {
        Livreur livreur = new Livreur("Fatima", "Zahra", "V2", "55555");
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
        Livreur l1 = new Livreur("A", "B", "V1", "123");
        Livreur l2 = new Livreur("C", "D", "V2", "456");
        when(livreurRepository.findAll()).thenReturn(List.of(l1, l2));

        List<Livreur> all = livreurService.getAllLivreurs();
        assertEquals(2, all.size());
        verify(livreurRepository, times(1)).findAll();
    }

    @Test
    public void testUpdateLivreur_success() {
        Livreur existing = new Livreur("Old", "Name", "V1", "111");
        when(livreurRepository.findById("1")).thenReturn(Optional.of(existing));
        when(livreurRepository.save(existing)).thenReturn(existing);

        Livreur updatedData = new Livreur("New", "Name", "V2", "222");
        Livreur result = livreurService.updateLivreur("1", updatedData);

        assertEquals("New", result.getNom());
        assertEquals("222", result.getTelephone());
        verify(livreurRepository, times(1)).findById("1");
        verify(livreurRepository, times(1)).save(existing);
    }

    @Test
    public void testUpdateLivreur_notFound() {
        when(livreurRepository.findById("99")).thenReturn(Optional.empty());

        Livreur updatedData = new Livreur("New", "Name", "V2", "222");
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
}
