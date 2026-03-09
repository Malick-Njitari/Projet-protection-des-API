package com.example.demo.controller;

import com.example.demo.model.AuditLog;
import com.example.demo.repository.AuditLogRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/audit")
@CrossOrigin(origins = "*")
@Tag(name = "Audit", description = "API de consultation des logs d'audit")
public class AuditController {
    
    @Autowired
    private AuditLogRepository auditLogRepository;
    
    @GetMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Récupérer tous les logs d'audit", description = "Retourne tous les logs d'audit (authentification requise)")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponse(responseCode = "200", description = "Logs d'audit récupérés avec succès")
    public ResponseEntity<List<AuditLog>> getAllAuditLogs() {
        List<AuditLog> logs = auditLogRepository.findAll();
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/user/{username}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Récupérer les logs d'un utilisateur", description = "Retourne tous les logs d'audit pour un utilisateur spécifique")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponse(responseCode = "200", description = "Logs d'audit de l'utilisateur récupérés")
    public ResponseEntity<List<AuditLog>> getAuditLogsByUser(
            @Parameter(description = "Nom d'utilisateur") @PathVariable String username) {
        List<AuditLog> logs = auditLogRepository.findByUsername(username);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/action/{action}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Récupérer les logs par action", description = "Retourne tous les logs d'audit pour une action spécifique (CREATE, UPDATE, DELETE)")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponse(responseCode = "200", description = "Logs d'audit de l'action récupérés")
    public ResponseEntity<List<AuditLog>> getAuditLogsByAction(
            @Parameter(description = "Type d'action (CREATE, UPDATE, DELETE)") @PathVariable String action) {
        List<AuditLog> logs = auditLogRepository.findByAction(action);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/entity/{entityType}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Récupérer les logs par type d'entité", description = "Retourne tous les logs d'audit pour un type d'entité spécifique")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponse(responseCode = "200", description = "Logs d'audit de l'entité récupérés")
    public ResponseEntity<List<AuditLog>> getAuditLogsByEntity(
            @Parameter(description = "Type d'entité (LIVRE, USER, etc.)") @PathVariable String entityType) {
        List<AuditLog> logs = auditLogRepository.findByEntityType(entityType);
        return ResponseEntity.ok(logs);
    }
}
