package com.example.demo.service;

import com.example.demo.model.AuditLog;
import com.example.demo.repository.AuditLogRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class AuditService {
    
    private static final Logger logger = LoggerFactory.getLogger("AUDIT");
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Autowired
    private AuditLogRepository auditLogRepository;
    
    public void logAction(String action, String entityType, Long entityId, Object details) {
        try {
            String username = getCurrentUsername();
            String ipAddress = getClientIpAddress();
            String detailsJson = convertToJson(details);
            
            AuditLog auditLog = new AuditLog(username, action, entityType, entityId, detailsJson, ipAddress);
            auditLogRepository.save(auditLog);
            
            // Log dans le fichier
            String logMessage = String.format(
                "[%s] USER: %s | ACTION: %s | ENTITY: %s | ID: %s | IP: %s | DETAILS: %s",
                LocalDateTime.now().format(formatter),
                username,
                action,
                entityType,
                entityId,
                ipAddress,
                detailsJson
            );
            logger.info(logMessage);
            
        } catch (Exception e) {
            logger.error("Erreur lors de l'enregistrement du log d'audit", e);
        }
    }
    
    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            return authentication.getName();
        }
        return "ANONYMOUS";
    }
    
    private String getClientIpAddress() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                String xForwardedFor = request.getHeader("X-Forwarded-For");
                if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
                    return xForwardedFor.split(",")[0];
                }
                return request.getRemoteAddr();
            }
        } catch (Exception e) {
            logger.warn("Impossible de récupérer l'adresse IP du client", e);
        }
        return "UNKNOWN";
    }
    
    private String convertToJson(Object object) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(object);
        } catch (Exception e) {
            return object != null ? object.toString() : "null";
        }
    }
}
