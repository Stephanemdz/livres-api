package com.formation.livresapi.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import javax.annotation.processing.Generated;
import java.util.List;
import java.util.ArrayList;


@Entity
@Table(name="livres")
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private Double prix;
    private int anneePublication;
    private Boolean disponible;
    @ManyToOne
    @JoinColumn(name = "auteur_id")
    private Auteur auteur;
    @ManyToMany
    @JoinTable(
            name = "livre_categorie",
            joinColumns = @JoinColumn(name = "livre_id"),
            inverseJoinColumns = @JoinColumn(name = "categorie_id")
    )
    private List<Categorie> categories = new ArrayList<>();


    @ManyToMany
    @JoinTable(name = "livre_categorie",
    joinColumns = @JoinColumn(name = "livre_id"),
    inverseJoinColumns = @JoinColumn(name = "categorie_id")
    )
    private List<Categorie> categorie = new ArrayList<>();

    public Livre(){}

    public Livre (Long id,String titre, Double prix, int  anneePublication, Boolean disponible, Auteur auteur) {
        this.id = id;
        this.titre = titre;
        this.prix = prix;
        this.anneePublication = anneePublication;
        this.disponible = disponible;
        this.auteur = auteur;
    }
    public long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public Double getPrix() {
        return prix;
    }
    public void setPrix(Double prix) {
        this.prix = prix;
    }
    public int getAnneePublication() {
        return anneePublication;
    }
    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }
    public Boolean getDisponible() {
        return disponible;
    }
    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
    public Auteur getAuteur() {
        return auteur;
    }
    public void setAuteur(Auteur auteur) {
        this.auteur = auteur;
    }
    public List<Categorie> getCategories() {
        return categories;
    }
    public void setCategories(List<Categorie> categories) {
        this.categories = categories;
    }

    @Override
    public String toString() {
        return "le livre";
    }
}
