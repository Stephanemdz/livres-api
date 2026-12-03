package com.formation.livresapi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.formation.livresapi.model.Categorie;
import java.util.Optional;

public interface CategorieRepository extends JpaRepository<Categorie ,Long> {
    Optional<Categorie> findByNomIgnoreCase(String nom);
}
