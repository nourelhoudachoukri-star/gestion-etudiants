package com.universite.gestion.controller;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository repository) {
        this.repository = repository;
    }

    // READ : afficher tous les étudiants
    @GetMapping
    public List<Etudiant> lister() {
        return repository.findAll();
    }

    // READ : afficher un étudiant par son identifiant
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> chercher(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE : ajouter un étudiant (ajout TP6)
    @PostMapping
    public ResponseEntity<Etudiant> ajouter(@Valid @RequestBody Etudiant etudiant) {
        Etudiant cree = repository.save(etudiant);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }
}