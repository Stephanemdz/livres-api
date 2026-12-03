package com.formation.livresapi.service;
import com.formation.livresapi.model.Categorie;
import com.formation.livresapi.repository.CategorieRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CategorieService {
    private final CategorieRepository categorieRepository;


    public  CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll();
    }

    public Categorie getCategorieById(Long id) {
        return categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categorie introuvable : " + id));
    }

    public Categorie creerCategorie(Categorie categorie) {
        return categorieRepository.save(categorie);
    }
}
