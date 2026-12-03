package com.formation.livresapi.controller;

import com.formation.livresapi.dto.LivreDTO;
import com.formation.livresapi.model.Livre;
import com.formation.livresapi.service.LivreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    public ResponseEntity<List<LivreDTO>> getAllLivres() {
        return ResponseEntity.ok(livreService.getAllLivres());
    }

    @PostMapping
    public ResponseEntity<LivreDTO> ajouterLivre(@Valid @RequestBody LivreDTO livreDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(livreService.ajouterLivre(livreDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivreDTO> modifierLivre(
            @PathVariable Long id,
            @Valid @RequestBody LivreDTO livreDTO) {
        return ResponseEntity.ok(livreService.modifierLivre(id, livreDTO));
    }


    // TODO : Ajoutez @DeleteMapping("/{id}"), @GetMapping("/recherche") (@RequestParam String titre)
    //        et @GetMapping("/auteur/{auteurId}") (@PathVariable Long auteurId)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerLivre(@PathVariable Long id) {
        livreService.supprimerLivre(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<LivreDTO>> rechercherParTitre(@RequestParam String titre) {
        return ResponseEntity.ok(livreService.rechercherParTitre(titre));
    }

    @GetMapping("/auteur/{auteurId}")
    public ResponseEntity<List<LivreDTO>> getLivresByAuteur(@PathVariable Long auteurId) {
        return ResponseEntity.ok(livreService.getLivresParAuteur(auteurId));
    }
}
