package com.formation.livresapi.controller;

import com.formation.livresapi.model.Auteur;
import com.formation.livresapi.service.AuteurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auteurs")
public class AuteurController {
    private final AuteurService auteurService;

    public AuteurController(AuteurService auteurService) {
        this.auteurService = auteurService;
    }

    @GetMapping
    public ResponseEntity<List<Auteur>> getAll() {
        return ResponseEntity.ok(auteurService.getAllAuteurs());
    }

    @PostMapping
    public ResponseEntity<Auteur> creer(@RequestBody Auteur auteur) {
        Auteur cree = auteurService.creerAuteur(auteur);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }
}
