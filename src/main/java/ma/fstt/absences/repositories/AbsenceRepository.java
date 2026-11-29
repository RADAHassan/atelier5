package ma.fstt.absences.repositories;

import ma.fstt.absences.entities.Absence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AbsenceRepository extends JpaRepository<Absence, Long> {

    @Query("select a from Absence a join fetch a.etudiant order by a.dateAbsence desc")
    List<Absence> findAllWithEtudiant();

    @Query("select a from Absence a join fetch a.etudiant e where e.id = :etudiantId order by a.dateAbsence desc")
    List<Absence> findByEtudiantId(@Param("etudiantId") Long etudiantId);

    @Query("select a from Absence a join fetch a.etudiant where a.id = :id")
    Optional<Absence> findByIdWithEtudiant(@Param("id") Long id);
}
