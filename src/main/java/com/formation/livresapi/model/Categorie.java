package com.formation.livresapi.model;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


@Entity
@Table(name="categories")
public class Categorie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    @JsonIgnore
    @ManyToMany(mappedBy = "categories")
    private List<Livre> livres = new ArrayList<>();


    public Categorie(){

    }
    public Categorie(String nom) {
        this.nom = nom;
    }


    public long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }


    @Override
    public String toString() {
        return "vous êtes de la catégorie " +  this.nom;
    }
}
