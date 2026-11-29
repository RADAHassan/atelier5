package ma.fstt.absences.services;

import ma.fstt.absences.entities.Absence;
import ma.fstt.absences.repositories.AbsenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class AbsenceServiceImpl implements AbsenceService {

    @Autowired
    private AbsenceRepository absenceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Absence> findAll() {
        return absenceRepository.findAllWithEtudiant();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Absence> findByEtudiant(Long etudiantId) {
        return absenceRepository.findByEtudiantId(etudiantId);
    }

    @Override
    @Transactional(readOnly = true)
    public Absence findById(Long id) {
        return absenceRepository.findByIdWithEtudiant(id)
                .orElseThrow(() -> new NoSuchElementException("Absence introuvable : " + id));
    }

    @Override
    public Absence save(Absence absence) {
        return absenceRepository.save(absence);
    }

    @Override
    public void deleteById(Long id) {
        absenceRepository.deleteById(id);
    }
}
