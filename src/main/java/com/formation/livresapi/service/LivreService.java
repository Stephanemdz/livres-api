package com.formation.livresapi.service;

import com.formation.livresapi.dto.LivreDTO;
import com.formation.livresapi.exception.LivreNotFoundException;
import com.formation.livresapi.mapper.LivreMapper;
import com.formation.livresapi.model.*;
import com.formation.livresapi.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Transactional
@Service
public class LivreService {

    private final LivreRepository livreRepository;
    private final AuteurRepository auteurRepository;
    private final CategorieRepository categorieRepository;
    private final LivreMapper livremapper;

    public LivreService(LivreRepository livreRepo, AuteurRepository auteurRepo, CategorieRepository catRepo, LivreMapper livreMapper) {
        this.livreRepository = livreRepo;
        this.auteurRepository = auteurRepo;
        this.categorieRepository = catRepo;
        this.livremapper = livreMapper;
    }

    public List<LivreDTO> getAllLivres() {
        return livreRepository.findAll().stream()
                .map(livremapper::toDTO)
                .toList();
    }

    public LivreDTO getLivreById(Long id) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new LivreNotFoundException("Livre introuvable : " + id));
        return livremapper.toDTO(livre);
    }

    public LivreDTO ajouterLivre(LivreDTO livreDTO) {
        Livre livre = livremapper.toEntity(livreDTO);
        if (livre.getPrix() != null && livre.getPrix() < 0) {
            throw new IllegalArgumentException("Le prix doit être positif ou nul.");
        }

        if (livreDTO.getAuteurId() != null) {
            Auteur auteur = auteurRepository.findById(livreDTO.getAuteurId())
                    .orElseThrow(() -> new RuntimeException("Auteur introuvable : " + livreDTO.getAuteurId()));
            livre.setAuteur(auteur);
        }

        if (livreDTO.getCategorieIds() != null && !livreDTO.getCategorieIds().isEmpty()) {
            List<Categorie> categories = categorieRepository.findAllById(livreDTO.getCategorieIds());
            livre.setCategories(categories);
        }

        return livremapper.toDTO(livreRepository.save(livre));
    }


    public void supprimerLivre(Long id) {
        if (!livreRepository.existsById(id)) {
            throw new LivreNotFoundException("Livre introuvable : " + id);
        }
        livreRepository.deleteById(id);
    }

    public List<LivreDTO> rechercherParTitre(String titre) {
        return livreRepository.findByTitreContainingIgnoreCase(titre).stream()
                .map(livremapper::toDTO)
                .toList();
    }

    public List<LivreDTO> getLivresParAuteur(Long auteurId) {
        return livreRepository.findByAuteurId(auteurId).stream()
                .map(livremapper::toDTO)
                .toList();
    }

    public LivreDTO modifierLivre(Long id, LivreDTO dto) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new LivreNotFoundException("Livre introuvable : " + id));

        livre.setTitre(dto.getTitre());
        livre.setPrix(dto.getPrix());
        livre.setAnneePublication(dto.getAnneePublication());
        livre.setDisponible(dto.getDisponible());

        if (dto.getAuteurId() != null) {
            Auteur auteur = auteurRepository.findById(dto.getAuteurId())
                    .orElseThrow(() -> new RuntimeException("Auteur introuvable : " + dto.getAuteurId()));
            livre.setAuteur(auteur);
        }

        if (dto.getCategorieIds() != null) {
            List<Categorie> categories = categorieRepository.findAllById(dto.getCategorieIds());
            livre.setCategories(categories);
        }

        return livremapper.toDTO(livreRepository.save(livre));
    }

}
