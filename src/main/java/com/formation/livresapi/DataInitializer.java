package com.formation.livresapi;

import com.formation.livresapi.dto.LivreDTO;
import com.formation.livresapi.model.Auteur;
import com.formation.livresapi.model.Categorie;
import com.formation.livresapi.repository.AuteurRepository;
import com.formation.livresapi.repository.CategorieRepository;
import com.formation.livresapi.service.LivreService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            AuteurRepository auteurRepository,
            CategorieRepository categorieRepository,
            LivreService livreService) {

        return args -> {
            System.out.println("\n================ INITIALISATION DES DONNÉES DE TEST ================\n");

            Auteur martin = auteurRepository.save(new Auteur("Martin", "Robert C.", "Américaine"));
            Auteur bloch = auteurRepository.save(new Auteur("Bloch", "Joshua", "Américaine"));

            Categorie architecture = categorieRepository.save(new Categorie("Architecture Logicielle"));
            Categorie javaCat = categorieRepository.save(new Categorie("Java & JVM"));
            Categorie bonnesPratiques = categorieRepository.save(new Categorie("Bonnes Pratiques"));

            LivreDTO cleanCode = new LivreDTO();
            cleanCode.setTitre("Clean Code");
            cleanCode.setPrix(35.90);
            cleanCode.setAnneePublication(2008);
            cleanCode.setDisponible(true);
            cleanCode.setAuteurId(martin.getId());
            cleanCode.setCategorieIds(Set.of(architecture.getId(), bonnesPratiques.getId()));
            livreService.ajouterLivre(cleanCode);

            LivreDTO effectiveJava = new LivreDTO();
            effectiveJava.setTitre("Effective Java");
            effectiveJava.setPrix(42.50);
            effectiveJava.setAnneePublication(2018);
            effectiveJava.setDisponible(true);
            effectiveJava.setAuteurId(bloch.getId());
            effectiveJava.setCategorieIds(Set.of(javaCat.getId(), bonnesPratiques.getId()));
            livreService.ajouterLivre(effectiveJava);

            System.out.println("-> Base H2 pré-remplie avec succès (" + livreService.getAllLivres().size() + " livres).");
            System.out.println("-> Interface Web accessible sur : http://localhost:8080/");
            System.out.println("\n====================================================================\n");
        };
    }
}