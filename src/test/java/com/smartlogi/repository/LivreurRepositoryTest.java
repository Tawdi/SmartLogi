package com.smartlogi.repository;

import com.smartlogi.entity.Livreur;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class LivreurRepositoryTest {

    private ClassPathXmlApplicationContext context;
    private LivreurRepository repo;

    @BeforeEach
    public void setUp(){
        context = new ClassPathXmlApplicationContext("applicationContext-test.xml");
        repo = context.getBean(LivreurRepository.class);

        // Nettoyer
        repo.deleteAll();
    }

    @Test
    public void testCreateLivreur() {
        // Use valid Moroccan phone number and proper vehicle name
        Livreur livreur = new Livreur("Fatima", "Zahra", "Moto", "0634567890");
        repo.save(livreur);

        List<Livreur> allLivreurs = repo.findAll();
        assertEquals(1, allLivreurs.size());
        assertEquals("Fatima", allLivreurs.get(0).getNom());
    }

    @Test
    public void testReadLivreurById() {
        // Use valid Moroccan phone number and proper vehicle name
        Livreur livreur = new Livreur("Omar", "Ali", "Voiture", "0645678901");
        repo.save(livreur);

        Optional<Livreur> found = repo.findById(livreur.getId());
        assertTrue(found.isPresent());
        assertEquals("Omar", found.get().getNom());
    }

    @Test
    public void testUpdateLivreur() {
        // Use valid Moroccan phone number and proper vehicle name
        Livreur livreur = new Livreur("Ahmed", "Ben", "Camion", "0656789012");
        repo.save(livreur);

        // Mettre à jour with valid phone number
        livreur.setTelephone("0667890123");
        repo.save(livreur);

        Livreur updated = repo.findById(livreur.getId()).get();
        assertEquals("0667890123", updated.getTelephone());
    }

    @Test
    public void testDeleteLivreur() {
        // Use valid Moroccan phone number and proper vehicle name
        Livreur livreur = new Livreur("Karim", "Mourad", "Vélo", "0678901234");
        repo.save(livreur);

        repo.deleteById(livreur.getId());

        List<Livreur> allLivreurs = repo.findAll();
        assertTrue(allLivreurs.isEmpty(), "Tous les livreurs devraient être supprimés");
    }

    @AfterEach
    public void tearDown() {
        context.close();
    }
}