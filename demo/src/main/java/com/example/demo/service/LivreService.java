package com.example.demo.service;

import com.example.demo.model.Livre;
import com.example.demo.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LivreService {
    
    @Autowired
    private LivreRepository livreRepository;
    
    @Autowired
    private AuditService auditService;
    
    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }
    
    public Livre getLivreById(Long id) {
        return livreRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Livre non trouvé avec l'id: " + id));
    }
    
    public Livre createLivre(Livre livre) {
        Livre newLivre = livreRepository.save(livre);
        auditService.logAction("CREATE", "LIVRE", newLivre.getId(), newLivre);
        return newLivre;
    }
    
    public Livre updateLivre(Long id, Livre livreDetails) {
        Livre livre = getLivreById(id);
        livre.setTitre(livreDetails.getTitre());
        livre.setAuteur(livreDetails.getAuteur());
        livre.setIsbn(livreDetails.getIsbn());
        livre.setDescription(livreDetails.getDescription());
        livre.setPrix(livreDetails.getPrix());
        livre.setAnneePublication(livreDetails.getAnneePublication());
        Livre updatedLivre = livreRepository.save(livre);
        auditService.logAction("UPDATE", "LIVRE", updatedLivre.getId(), updatedLivre);
        return updatedLivre;
    }
    
    public void deleteLivre(Long id) {
        Livre livre = getLivreById(id);
        livreRepository.delete(livre);
        auditService.logAction("DELETE", "LIVRE", id, "Livre supprimé");
    }
}
