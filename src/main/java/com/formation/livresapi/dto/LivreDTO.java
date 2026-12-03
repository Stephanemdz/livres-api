package com.formation.livresapi.dto;

import jakarta.validation.constraints.*;
import java.util.HashSet;
import java.util.Set;

public class LivreDTO {

    private Long id;
    @NotBlank(message = "Le titre est obligatoire.")
    private String titre;

    @NotNull(message = "Le prix est obligatoire.")
    @PositiveOrZero(message = "Le prix doit être positif ou nul.")
    private Double prix;

    @Min(value = 1000, message = "Année minimale : 1000")
    @Max(value = 2100, message = "Année maximale : 2100")
    private Integer anneePublication;

    private Boolean disponible;

    @NotNull(message = "L'identifiant de l'auteur est obligatoire.")
    private Long auteurId;
    private String auteurNomComplet;

    private Set<Long> categorieIds = new HashSet<>();
    private Set<String> categorieNoms = new HashSet<>();



    // TODO : Générez le constructeur vide + tous les Getters et Setters (Clic droit -> Generate)
    // Constructeur vide (obligatoire pour Jackson)
    public LivreDTO() {
    }

    // Constructeur complet
    public LivreDTO(Long id, String titre, Double prix, Integer anneePublication, Boolean disponible,
                    Long auteurId, String auteurNomComplet, Set<Long> categorieIds, Set<String> categorieNoms) {
        this.id = id;
        this.titre = titre;
        this.prix = prix;
        this.anneePublication = anneePublication;
        this.disponible = disponible;
        this.auteurId = auteurId;
        this.auteurNomComplet = auteurNomComplet;
        this.categorieIds = categorieIds;
        this.categorieNoms = categorieNoms;
    }

    // Getters et Setters
    public Long getId() {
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

    public Integer getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(Integer anneePublication) {
        this.anneePublication = anneePublication;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Long getAuteurId() {
        return auteurId;
    }

    public void setAuteurId(Long auteurId) {
        this.auteurId = auteurId;
    }

    public String getAuteurNomComplet() {
        return auteurNomComplet;
    }

    public void setAuteurNomComplet(String auteurNomComplet) {
        this.auteurNomComplet = auteurNomComplet;
    }

    public Set<Long> getCategorieIds() {
        return categorieIds;
    }

    public void setCategorieIds(Set<Long> categorieIds) {
        this.categorieIds = categorieIds;
    }

    public Set<String> getCategorieNoms() {
        return categorieNoms;
    }

    public void setCategorieNoms(Set<String> categorieNoms) {
        this.categorieNoms = categorieNoms;
    }
}
