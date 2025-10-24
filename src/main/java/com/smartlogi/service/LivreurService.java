package com.smartlogi.service;

import com.smartlogi.entity.Livreur;
import com.smartlogi.exception.ResourceNotFoundException;
import com.smartlogi.repository.LivreurRepository;
import com.smartlogi.util.ValidationUtil;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class LivreurService {

    private final LivreurRepository livreurRepository;

    public LivreurService(LivreurRepository repository) {
        livreurRepository = repository;
    }

    @Transactional
    public Livreur createLivreur(Livreur livreur) {
        ValidationUtil.validate(livreur);
        return livreurRepository.save(livreur);
    }

    @Transactional(readOnly = true)
    public Livreur getLivreurById(String id) {
        return livreurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Livreur> getAllLivreurs() {
        return livreurRepository.findAll();
    }

    @Transactional
    public Livreur updateLivreur(String id, Livreur updatedLivreur) {
        Livreur existingLivreur = livreurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur not found with id: " + id));
        ValidationUtil.validate(updatedLivreur, "Invalid livreur data");
        existingLivreur.setNom(updatedLivreur.getNom());
        existingLivreur.setPrenom(updatedLivreur.getPrenom());
        existingLivreur.setVehicule(updatedLivreur.getVehicule());
        existingLivreur.setTelephone(updatedLivreur.getTelephone());
        return livreurRepository.save(existingLivreur);
    }

    @Transactional
    public void deleteLivreur(String id) {
        if (!livreurRepository.existsById(id)) {
            throw new ResourceNotFoundException("Livreur not found with id: " + id);
        }
        livreurRepository.deleteById(id);
    }
}
