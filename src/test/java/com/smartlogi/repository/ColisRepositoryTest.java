package com.smartlogi.repository;

import com.smartlogi.entity.Colis;
import com.smartlogi.entity.Livreur;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ColisRepositoryTest {

    private ClassPathXmlApplicationContext context;
    private LivreurRepository livreurRepo;
    private ColisRepository colisRepo;

    @BeforeEach
    public void setUp() {
        context = new ClassPathXmlApplicationContext("applicationContext-test.xml");
        livreurRepo = context.getBean(LivreurRepository.class);
        colisRepo = context.getBean(ColisRepository.class);


        // Nettoyer
        colisRepo.deleteAll();
        livreurRepo.deleteAll();
    }

    @Test
    public void testCreateColis() {
        Livreur livreur = new Livreur("Omar", "Ali", "3333333", "1234567891");
        livreurRepo.save(livreur);
        Colis colis = new Colis("Destinataire1", "Adresse1", 2.5, Colis.Statut.PREPARATION);
        colis.setLivreur(livreur);

        colisRepo.save(colis);
        List<Colis> allColis = colisRepo.findAll();
        assertEquals(1, allColis.size());
        assertEquals("Destinataire1", allColis.get(0).getDestinataire());

    }


    @Test
    public void testReadColisById() {
        Colis colis = new Colis("Ahmed", "Rue 123", 1.2, Colis.Statut.PREPARATION);
        colisRepo.save(colis);

        Optional<Colis> found = colisRepo.findById(colis.getId());
        assertTrue(found.isPresent());
        assertEquals("Ahmed", found.get().getDestinataire());
    }

    @Test
    public void testUpdateColis() {
        Colis colis = new Colis("JK", "Adresse2", 3.0, Colis.Statut.PREPARATION);
        colisRepo.save(colis);

        colis.setStatut(Colis.Statut.EN_TRANSIT);
        colisRepo.save(colis);

        Colis updated = colisRepo.findById(colis.getId()).get();
        assertEquals(Colis.Statut.EN_TRANSIT, updated.getStatut());
    }

    @Test
    public void testDeleteColis() {
        Colis colis = new Colis("Fatima", "Rue 45", 4.0, Colis.Statut.PREPARATION);
        colisRepo.save(colis);

        colisRepo.deleteById(colis.getId());
//        assertTrue(colisRepo.findAll().isEmpty());

        Optional<Colis> deleted = colisRepo.findById(colis.getId());
        assertTrue(deleted.isEmpty(), "Le colis devrait avoir été supprimé");
    }

    @Test
    public void testFindByLivreurId() {

        Livreur livreur1 = new Livreur("Omar", "Ali", "3333333", "1234567891");
        Livreur livreur2 = new Livreur("Ahmed", "Gfd", "8765", "7654567891");
        livreurRepo.save(livreur1);
        livreurRepo.save(livreur2);


        colisRepo.save(new Colis("Dest1", "Adr1", 1.0, Colis.Statut.PREPARATION,livreur1));
        colisRepo.save(new Colis("Dest2", "Adr2", 2.0, Colis.Statut.PREPARATION,livreur1));
        colisRepo.save(new Colis("Dest3", "Adr3", 3.0, Colis.Statut.PREPARATION,livreur2));

        List<Colis> colisLivreur1 = colisRepo.findByLivreurId(livreur1.getId());
        assertEquals(2, colisLivreur1.size());

        List<Colis> colisLivreur2 = colisRepo.findByLivreurId(livreur2.getId());
        assertEquals(1, colisLivreur2.size());
    }

    @AfterEach
    public void tearDown() {
        context.close();
    }

}
