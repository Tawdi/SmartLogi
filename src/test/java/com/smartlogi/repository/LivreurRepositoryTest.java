package com.smartlogi.repository;


import com.smartlogi.entity.Livreur;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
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
        Livreur livreur = new Livreur("Fatima", "Zahra", "55555", "0987654321");
        repo.save(livreur);

        List<Livreur> allLivreurs = repo.findAll();
        assertEquals(1, allLivreurs.size());
        assertEquals("Fatima", allLivreurs.get(0).getNom());
    }

    @Test
    public void testReadLivreurById() {
        Livreur livreur = new Livreur("Omar", "Ali", "33333", "123456789");
        repo.save(livreur);

        Optional<Livreur> found = repo.findById(livreur.getId());
        assertTrue(found.isPresent());
        assertEquals("Omar", found.get().getNom());
    }

    @Test
    public void testUpdateLivreur() {
        Livreur livreur = new Livreur("Ahmed", "Gfd", "8765", "7654567891");
        repo.save(livreur);

        // Mettre à jour
        livreur.setTelephone("111111");
        repo.save(livreur);

        Livreur updated = repo.findById(livreur.getId()).get();
        assertEquals("111111", updated.getTelephone());
    }

    @Test
    public void testDeleteLivreur() {
        Livreur livreur = new Livreur("JK", "Aze", "2345", "1234576541");
        repo.save(livreur);

        repo.deleteById(livreur.getId());
        assertTrue(repo.findAll().isEmpty());
    }

    @AfterEach
    public void tearDown() {
        context.close();
    }
}
