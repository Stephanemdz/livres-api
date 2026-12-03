package com.formation.livresapi.service;

import com.formation.livresapi.model.Auteur;
import com.formation.livresapi.repository.AuteurRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuteurService {
    private final AuteurRepository auteurRepository;

    // Injection par constructeur
    public AuteurService(AuteurRepository auteurRepository) {
        this.auteurRepository = auteurRepository;
    }

    public List<Auteur> getAllAuteurs() {
        return auteurRepository.findAll();
    }

    public Auteur getAuteurById(Long id) {
        return auteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auteur introuvable : " + id));
    }

    public Auteur creerAuteur(Auteur auteur) {
        return auteurRepository.save(auteur);
    }

}
