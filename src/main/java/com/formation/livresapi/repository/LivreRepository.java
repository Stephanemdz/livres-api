package com.formation.livresapi.repository;
import com.formation.livresapi.model.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LivreRepository extends JpaRepository<Livre,Long> {
    List<Livre> findByTitreContainingIgnoreCase(String titre);
    List<Livre> findByDisponibleTrue();
    List<Livre> findByAuteurId(Long auteurId);
    List<Livre> findByCategoriesId(Long categorieId);

}
