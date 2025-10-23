package com.smartlogi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "colis")
public class Colis extends BaseEntity   {

    @Column(nullable = false)
    private String destinataire;

    @Column(nullable = false)
    private String adresse;

    @Column(nullable = false)
    private double poids;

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