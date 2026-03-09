package com.example.demo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@Table(name = "livres")
@Schema(description = "Modèle représentant un livre")
public class Livre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant unique du livre", example = "1")
    private Long id;
    
    @Column(nullable = false)
    @Schema(description = "Titre du livre", example = "Le Seigneur des Anneaux", required = true)
    private String titre;
    
    @Column(nullable = false)
    @Schema(description = "Auteur du livre", example = "J.R.R. Tolkien", required = true)
    private String auteur;
    
    @Column(nullable = false)
    @Schema(description = "ISBN du livre", example = "978-2-253-04940-9", required = true)
    private String isbn;
    
    @Schema(description = "Description du livre", example = "Une épopée fantastique incontournable")
    private String description;
    
    @Column(nullable = false)
    @Schema(description = "Prix du livre en euros", example = "25.99", required = true)
    private Double prix;
    
    @Schema(description = "Année de publication du livre", example = "1954")
    private Integer anneePublication;
    
    public Livre() {}
    
    public Livre(String titre, String auteur, String isbn, Double prix) {
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.prix = prix;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitre() {
        return titre;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
    public String getAuteur() {
        return auteur;
    }
    
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Double getPrix() {
        return prix;
    }
    
    public void setPrix(Double prix) {
        this.prix = prix;
    }
    
    public Integer getAnneePublication() {
        return anneePublication;
    }
    
    public void setAnneePublication(Integer anneePublication) {
        this.anneePublication = anneePublication;
    }
}
