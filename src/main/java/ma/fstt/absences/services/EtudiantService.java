package ma.fstt.absences.services;

import ma.fstt.absences.entities.Etudiant;

import java.util.List;

public interface EtudiantService {
    List<Etudiant> findAll(String recherche);
    Etudiant findById(Long id);
    Etudiant save(Etudiant etudiant);
    void deleteById(Long id);
}
