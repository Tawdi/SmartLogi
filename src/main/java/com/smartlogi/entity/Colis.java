package com.smartlogi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "colis")
public class Colis extends BaseEntity   {

    @NotBlank(message = "Destinataire is mandatory")
    @Size(min = 2, max = 100, message = "Destinataire must be between 2 and 100 characters")
    @Column(nullable = false)
    private String destinataire;


    @NotBlank(message = "Adresse is mandatory")
    @Size(min = 5, max = 255, message = "Adresse must be between 5 and 255 characters")
    @Column(nullable = false)
    private String adresse;


    @NotNull(message = "Poids is mandatory")
    @Positive(message = "Poids must be positive")
    @DecimalMin(value = "0.1", message = "Poids must be at least 0.1 kg")
    @DecimalMax(value = "100.0", message = "Poids cannot exceed 100 kg")
    @Column(nullable = false)
    private double poids;

    @NotNull(message = "Statut is mandatory")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statut statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_livreur", nullable = true)
    @JsonIgnore
    private Livreur livreur;

    // Enum for statut
    public enum Statut {
        PREPARATION,
        EN_TRANSIT,
        LIVRE
    }

    public Colis() {}

    public Colis(String destinataire, String adresse, double poids, Statut statut) {
        this.destinataire = destinataire;
        this.adresse = adresse;
        this.poids = poids;
        this.statut = statut;
    }
    public Colis(String destinataire, String adresse, double poids, Statut statut , Livreur livreur) {
        this.destinataire = destinataire;
        this.adresse = adresse;
        this.poids = poids;
        this.statut = statut;
        this.setLivreur(livreur);
    }

    // Getters and Setters

    public String getDestinataire() {
        return destinataire;
    }

    public void setDestinataire(String destinataire) {
        this.destinataire = destinataire;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public Livreur getLivreur() {
        return livreur;
    }

    public void setLivreur(Livreur livreur) {
        this.livreur = livreur;
    }

    @Override
    public String toString() {
        return "Colis{id=" + getId() + ", destinataire='" + destinataire + "', adresse='" + adresse + "', poids=" + poids + ", statut='" + statut + "', idLivreur=" + (livreur != null ? livreur.getId() : null) + "}";
    }
}