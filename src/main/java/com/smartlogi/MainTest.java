package com.smartlogi;

import com.smartlogi.entity.Colis;
import com.smartlogi.entity.Livreur;
import com.smartlogi.repository.ColisRepository;
import com.smartlogi.repository.LivreurRepository;
import com.smartlogi.service.ColisService;
import com.smartlogi.service.LivreurService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class MainTest {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get services from Spring container
        ColisService colisService = context.getBean("colisService", ColisService.class);
        LivreurService livreurService = context.getBean("livreurService", LivreurService.class);

//        ColisRepository coliRepo = context.getBean(ColisRepository.class);
//        LivreurRepository livreurRepo = context.getBean(LivreurRepository.class);
//        coliRepo.deleteAll();
//        livreurRepo.deleteAll();
        System.out.println("=== Testing Livreur Functionality ===");


        // Test creating livreurs
        Livreur livreur1 = new Livreur("Dupont", "Jean", "Vélo électrique", "0123456789");
        Livreur livreur2 = new Livreur("Martin", "Marie", "Camionnette", "0987654321");

        Livreur savedLivreur1 = livreurService.createLivreur(livreur1);
        Livreur savedLivreur2 = livreurService.createLivreur(livreur2);

        System.out.println("Created Livreur 1: " + savedLivreur1);
        System.out.println("Created Livreur 2: " + savedLivreur2);

        // Test getting all livreurs
        List<Livreur> allLivreurs = livreurService.getAllLivreurs();
        System.out.println("\nAll Livreurs:");
        allLivreurs.forEach(System.out::println);

        System.out.println("\n=== Testing Colis Functionality ===");

        // Test creating colis without livreur
        Colis colis1 = new Colis("Alice Smith", "123 Main St, Paris", 2.5, Colis.Statut.PREPARATION);
        Colis colis2 = new Colis("Bob Johnson", "456 Oak Ave, Lyon", 5.0, Colis.Statut.PREPARATION);
        Colis colis3 = new Colis("Charlie Brown", "789 Pine Rd, Marseille", 1.2, Colis.Statut.PREPARATION);

        Colis savedColis1 = colisService.createColis(colis1);
        Colis savedColis2 = colisService.createColis(colis2);
        Colis savedColis3 = colisService.createColis(colis3);

        System.out.println("Created Colis 1: " + savedColis1);
        System.out.println("Created Colis 2: " + savedColis2);
        System.out.println("Created Colis 3: " + savedColis3);

        // Test assigning colis to livreurs
        System.out.println("\n=== Testing Colis Assignment ===");
        Colis assignedColis1 = colisService.assignColisToLivreur(savedColis1.getId(), savedLivreur1.getId());
        Colis assignedColis2 = colisService.assignColisToLivreur(savedColis2.getId(), savedLivreur1.getId());
        Colis assignedColis3 = colisService.assignColisToLivreur(savedColis3.getId(), savedLivreur2.getId());

        System.out.println("Assigned Colis 1 to Livreur 1: " + assignedColis1);
        System.out.println("Assigned Colis 2 to Livreur 1: " + assignedColis2);
        System.out.println("Assigned Colis 3 to Livreur 2: " + assignedColis3);

        // Test updating colis status
        System.out.println("\n=== Testing Status Updates ===");
        Colis updatedColis1 = colisService.updateColisStatus(savedColis1.getId(), Colis.Statut.EN_TRANSIT);
        Colis updatedColis3 = colisService.updateColisStatus(savedColis3.getId(), Colis.Statut.LIVRE);

        System.out.println("Updated Colis 1 status: " + updatedColis1);
        System.out.println("Updated Colis 3 status: " + updatedColis3);

        // Test getting colis by livreur
        System.out.println("\n=== Testing Colis by Livreur ===");
        List<Colis> colisByLivreur1 = colisService.getColisByLivreurId(savedLivreur1.getId());
        List<Colis> colisByLivreur2 = colisService.getColisByLivreurId(savedLivreur2.getId());

        System.out.println("Colis assigned to Livreur 1:");
        colisByLivreur1.forEach(System.out::println);

        System.out.println("Colis assigned to Livreur 2:");
        colisByLivreur2.forEach(System.out::println);

        // Test getting all colis
        System.out.println("\n=== All Colis ===");
        List<Colis> allColis = colisService.getAllColis();
        allColis.forEach(System.out::println);

        // Test updating colis information
        System.out.println("\n=== Testing Colis Update ===");
        Colis colisToUpdate = new Colis("Alice Smith Updated", "123 Main St Apt 4B, Paris", 3.0, Colis.Statut.EN_TRANSIT);
        Colis updatedColis = colisService.updateColis(savedColis1.getId(), colisToUpdate);
        System.out.println("Updated Colis: " + updatedColis);

        // Test getting colis by ID
        System.out.println("\n=== Testing Get Colis by ID ===");
        Colis foundColis = colisService.getColisById(savedColis2.getId());
        System.out.println("Found Colis by ID: " + foundColis);

        // Test updating livreur information
        System.out.println("\n=== Testing Livreur Update ===");
        Livreur livreurToUpdate = new Livreur("Martin Updated", "Marie-Claire", "Camionnette Renault", "0987654321");
        Livreur updatedLivreur = livreurService.updateLivreur(savedLivreur2.getId(), livreurToUpdate);
        System.out.println("Updated Livreur: " + updatedLivreur);

        // Test getting livreur by ID
        System.out.println("\n=== Testing Get Livreur by ID ===");
        Livreur foundLivreur = livreurService.getLivreurById(savedLivreur1.getId());
        System.out.println("Found Livreur by ID: " + foundLivreur);

        // Final state
        System.out.println("\n=== Final State ===");
        System.out.println("All Livreurs:");
        livreurService.getAllLivreurs().forEach(System.out::println);

        System.out.println("\nAll Colis:");
        colisService.getAllColis().forEach(System.out::println);

//        // Clean up (optional - comment out if you want to keep data)
//        System.out.println("\n=== Cleanup ===");
//        colisService.deleteColis(savedColis1.getId());
//        colisService.deleteColis(savedColis2.getId());
//        colisService.deleteColis(savedColis3.getId());
//        livreurService.deleteLivreur(savedLivreur1.getId());
//        livreurService.deleteLivreur(savedLivreur2.getId());
//
//        System.out.println("Cleanup completed!");

        ((ClassPathXmlApplicationContext) context).close();
    }
}