package com.formation.livresapi.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import javax.annotation.processing.Generated;
import java.util.List;
import java.util.ArrayList;




@Entity
@Table(name="auteurs")
public class Auteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nom;
    private String prenom;
    private String nationalite;
    @JsonIgnore
    @OneToMany(mappedBy = "auteur")
    private List<Livre> livres = new ArrayList<>();

    public Auteur() {} // Constructeur vide obligatoire

    public Auteur(String nom, String prenom, String nationalite) {

        this.nom = nom;
        this.prenom = prenom;
        this.nationalite = nationalite;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getNationalite() { return nationalite; }
    public void setNationalite(String nationalite) { this.nationalite = nationalite; }

    @Override
    public String toString() {
        return prenom + " " + nom + " (" + nationalite + ")";
    }

}
