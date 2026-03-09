package com.example.demo.controller;

import com.example.demo.model.Livre;
import com.example.demo.service.LivreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/livres")
@CrossOrigin(origins = "*")
@Tag(name = "Livres", description = "API de gestion des livres")
public class LivreController {
    
    @Autowired
    private LivreService livreService;
    
    @GetMapping
    @Operation(summary = "Récupérer tous les livres", description = "Retourne la liste complète de tous les livres")
    @ApiResponse(responseCode = "200", description = "Liste des livres récupérée avec succès")
    public ResponseEntity<List<Livre>> getAllLivres() {
        List<Livre> livres = livreService.getAllLivres();
        return ResponseEntity.ok(livres);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un livre par ID", description = "Retourne un livre spécifique en fonction de son ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Livre trouvé"),
        @ApiResponse(responseCode = "404", description = "Livre non trouvé")
    })
    public ResponseEntity<Livre> getLivreById(
            @Parameter(description = "ID du livre à récupérer") @PathVariable Long id) {
        Livre livre = livreService.getLivreById(id);
        return ResponseEntity.ok(livre);
    }
    
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Créer un nouveau livre", description = "Crée un nouveau livre dans la base de données (authentification requise)")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Livre créé avec succès"),
        @ApiResponse(responseCode = "401", description = "Non authentifié - JWT token manquant ou invalide")
    })
    public ResponseEntity<Livre> createLivre(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Données du livre à créer",
                required = true,
                content = @Content(schema = @Schema(implementation = Livre.class))
            )
            @RequestBody Livre livre) {
        Livre newLivre = livreService.createLivre(livre);
        return ResponseEntity.status(HttpStatus.CREATED).body(newLivre);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Mettre à jour un livre", description = "Met à jour les informations d'un livre existant (authentification requise)")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Livre mis à jour avec succès"),
        @ApiResponse(responseCode = "401", description = "Non authentifié - JWT token manquant ou invalide"),
        @ApiResponse(responseCode = "404", description = "Livre non trouvé")
    })
    public ResponseEntity<Livre> updateLivre(
            @Parameter(description = "ID du livre à mettre à jour") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Nouvelles données du livre",
                required = true,
                content = @Content(schema = @Schema(implementation = Livre.class))
            )
            @RequestBody Livre livreDetails) {
        Livre updatedLivre = livreService.updateLivre(id, livreDetails);
        return ResponseEntity.ok(updatedLivre);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Supprimer un livre", description = "Supprime un livre de la base de données (authentification requise)")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Livre supprimé avec succès"),
        @ApiResponse(responseCode = "401", description = "Non authentifié - JWT token manquant ou invalide"),
        @ApiResponse(responseCode = "404", description = "Livre non trouvé")
    })
    public ResponseEntity<Void> deleteLivre(
            @Parameter(description = "ID du livre à supprimer") @PathVariable Long id) {
        livreService.deleteLivre(id);
        return ResponseEntity.noContent().build();
    }
}
