package ma.fstt.absences.services;

import ma.fstt.absences.entities.Etudiant;
import ma.fstt.absences.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class EtudiantServiceImpl implements EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Etudiant> findAll(String recherche) {
        if (recherche == null || recherche.isBlank()) {
            return etudiantRepository.findAll();
        }
        return etudiantRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(recherche, recherche);
    }

    @Override
    @Transactional(readOnly = true)
    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Étudiant introuvable : " + id));
    }

    @Override
    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void deleteById(Long id) {
        etudiantRepository.deleteById(id);
    }
}
