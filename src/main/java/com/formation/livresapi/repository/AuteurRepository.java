package com.formation.livresapi.repository;
import com.formation.livresapi.model.Auteur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AuteurRepository extends JpaRepository<Auteur, Long>{
    // Génère : SELECT * FROM auteurs WHERE LOWER(nom) LIKE %?%
    List<Auteur> findByNomContainingIgnoreCase(String nom);
}
