package com.example.demo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
@Schema(description = "Modèle représentant un utilisateur")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant unique de l'utilisateur", example = "1")
    private Long id;
    
    @Column(nullable = false, unique = true)
    @Schema(description = "Nom d'utilisateur", example = "admin", required = true)
    private String username;
    
    @Column(nullable = false)
    @Schema(description = "Mot de passe (hashé)", required = true)
    private String password;
    
    @Column(nullable = false)
    @Schema(description = "Email de l'utilisateur", example = "admin@example.com", required = true)
    private String email;
    
    public User() {}
    
    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}
