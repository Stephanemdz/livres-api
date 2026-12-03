package com.formation.livresapi.mapper;

import com.formation.livresapi.dto.LivreDTO;
import com.formation.livresapi.model.Categorie;
import com.formation.livresapi.model.Livre;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class LivreMapper {

    public LivreDTO toDTO(Livre livre) {
        if (livre == null) return null;
        LivreDTO dto = new LivreDTO();
        dto.setId(livre.getId());
        dto.setTitre(livre.getTitre());
        dto.setPrix(livre.getPrix());
        dto.setAnneePublication(livre.getAnneePublication());
        dto.setDisponible(livre.getDisponible());
        if (livre.getAuteur() != null) {
            dto.setAuteurId(livre.getAuteur().getId());
            dto.setAuteurNomComplet(livre.getAuteur().getPrenom() + " " + livre.getAuteur().getNom());
        }
        if (livre.getCategories() != null) {
            dto.setCategorieIds(livre.getCategories().stream().map(Categorie::getId).collect(Collectors.toSet()));
            dto.setCategorieNoms(livre.getCategories().stream().map(Categorie::getNom).collect(Collectors.toSet()));
        }
        return dto;
    }

    public Livre toEntity(LivreDTO dto) {
        if (dto == null) return null;
        Livre livre = new Livre();
        livre.setId(dto.getId());
        livre.setTitre(dto.getTitre());
        livre.setPrix(dto.getPrix());
        livre.setAnneePublication(dto.getAnneePublication());
        livre.setDisponible(dto.getDisponible());
        return livre;
    }
}
