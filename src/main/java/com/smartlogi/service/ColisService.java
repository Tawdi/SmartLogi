package com.smartlogi.service;

import com.smartlogi.entity.Colis;
import com.smartlogi.entity.Livreur;
import com.smartlogi.exception.ResourceNotFoundException;
import com.smartlogi.repository.ColisRepository;
import com.smartlogi.repository.LivreurRepository;
import com.smartlogi.util.ValidationUtil;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public class ColisService {

    private ColisRepository colisRepository;
    private LivreurRepository livreurRepository;

    // Setter Injection for colisRepository
    public void setColisRepository(ColisRepository colisRepository) {
        this.colisRepository = colisRepository;
    }

    // Property Injection for livreurRepository (via setter)
    public void setLivreurRepository(LivreurRepository livreurRepository) {
        this.livreurRepository = livreurRepository;
    }

    @Transactional
    public Colis createColis(Colis colis) {
        ValidationUtil.validate(colis);
        return colisRepository.save(colis);
    }

    @Transactional(readOnly = true)
    public Colis getColisById(String id) {
        return colisRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Colis not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Colis> getAllColis() {
        return colisRepository.findAll();
    }

    @Transactional
    public Colis updateColis(String id, Colis updatedColis) {
        Colis existingColis = colisRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Colis not found with id: " + id));

        ValidationUtil.validate(updatedColis, "Invalid colis data");

        existingColis.setDestinataire(updatedColis.getDestinataire());
        existingColis.setAdresse(updatedColis.getAdresse());
        existingColis.setPoids(updatedColis.getPoids());
        existingColis.setStatut(updatedColis.getStatut());
        return colisRepository.save(existingColis);
    }

    @Transactional
    public void deleteColis(String id) {
        if (!colisRepository.existsById(id)) {
            throw new ResourceNotFoundException("Colis not found with id: " + id);
        }
        colisRepository.deleteById(id);
    }

    @Transactional
    public Colis assignColisToLivreur(String colisId, String livreurId) {
        Colis colis = colisRepository.findById(colisId)
                .orElseThrow(() -> new ResourceNotFoundException("Colis not found with id: " + colisId));
        Livreur livreur = livreurRepository.findById(livreurId)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur not found with id: " + livreurId));
        colis.setLivreur(livreur);
        livreur.addColis(colis); // Maintain bidirectional relationship
        return colisRepository.save(colis);
    }

    @Transactional
    public Colis updateColisStatus(String colisId, Colis.Statut statut) {
        Colis colis = colisRepository.findById(colisId)
                .orElseThrow(() -> new ResourceNotFoundException("Colis not found with id: " + colisId));
        colis.setStatut(statut);
        return colisRepository.save(colis);
    }

    @Transactional(readOnly = true)
    public List<Colis> getColisByLivreurId(String livreurId) {
        if (!livreurRepository.existsById(livreurId)) {
            throw new ResourceNotFoundException("Livreur not found with id: " + livreurId);
        }
        return colisRepository.findByLivreurId(livreurId);
    }
}