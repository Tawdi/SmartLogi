package com.smartlogi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "livreur")
public class Livreur extends BaseEntity{


    @NotBlank(message = "Nom is mandatory")
    @Size(min = 2, max = 50, message = "Nom must be between 2 and 50 characters")
    @Pattern(regexp = "^[a-zA-ZÀ-ÿ\\s\\-']+$", message = "Nom can only contain letters, spaces, hyphens, and apostrophes")
    @Column(nullable = false)
    private String nom;

    @NotBlank(message = "Prenom is mandatory")
    @Size(min = 2, max = 50, message = "Prenom must be between 2 and 50 characters")
    @Pattern(regexp = "^[a-zA-ZÀ-ÿ\\s\\-']+$", message = "Prenom can only contain letters, spaces, hyphens, and apostrophes")
    @Column(nullable = false)
    private String prenom;

    @NotBlank(message = "Vehicule is mandatory")
    @Size(min = 2, max = 50, message = "Vehicule must be between 2 and 50 characters")
    @Column(nullable = false)
    private String vehicule;

    @NotBlank(message = "Telephone is mandatory")
    @Pattern(regexp = "^(\\+212|0)[1-9](\\d{2}){4}$", message = "Telephone must be a valid Maroc phone number")
    @Column(nullable = false)
    private String telephone;

    @OneToMany(mappedBy = "livreur", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Colis> colis = new ArrayList<>();

    // Default constructor for JPA
    public Livreur() {}

    // Constructor for creating instances
    public Livreur(String nom, String prenom, String vehicule, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.vehicule = vehicule;
        this.telephone = telephone;
    }

    // Getters and Setters

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getVehicule() {
        return vehicule;
    }

    public void setVehicule(String vehicule) {
        this.vehicule = vehicule;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public List<Colis> getColis() {
        return colis;
    }

    public void setColis(List<Colis> colis) {
        this.colis = colis;
    }

    // Helper method to add a Colis
    public void addColis(Colis colis) {
        this.colis.add(colis);
        colis.setLivreur(this);
    }

    // Helper method to remove a Colis
    public void removeColis(Colis colis) {
        this.colis.remove(colis);
        colis.setLivreur(null);
    }

    @Override
    public String toString() {
        return "Livreur{id=" + getId() + ", nom='" + nom + "', prenom='" + prenom + "', vehicule='" + vehicule + "', telephone='" + telephone + "'}";
    }
}