package ma.fstt.absences.services;

import ma.fstt.absences.entities.Absence;

import java.util.List;

public interface AbsenceService {
    List<Absence> findAll();
    List<Absence> findByEtudiant(Long etudiantId);
    Absence findById(Long id);
    Absence save(Absence absence);
    void deleteById(Long id);
}
