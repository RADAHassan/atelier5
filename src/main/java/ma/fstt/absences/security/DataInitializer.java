package ma.fstt.absences.security;

import ma.fstt.absences.entities.*;
import ma.fstt.absences.repositories.AbsenceRepository;
import ma.fstt.absences.repositories.AppUserRepository;
import ma.fstt.absences.repositories.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

/** Données de démonstration insérées au premier démarrage (base vide). */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(AppUserRepository users, EtudiantRepository etudiants,
                               AbsenceRepository absences, PasswordEncoder encoder) {
        return args -> {
            if (users.count() == 0) {
                users.save(new AppUser("admin", encoder.encode("admin123"), Role.ADMIN));
                users.save(new AppUser("prof", encoder.encode("prof123"), Role.ENSEIGNANT));
            }
            if (etudiants.count() == 0) {
                Etudiant e1 = etudiant("Alaoui", "Yassine", LocalDate.of(2021, 3, 14), "Petite section", "Mme Alaoui", "0612345678");
                Etudiant e2 = etudiant("Benani", "Salma", LocalDate.of(2020, 9, 2), "Moyenne section", "M. Benani", "0623456789");
                Etudiant e3 = etudiant("Tazi", "Adam", LocalDate.of(2019, 11, 27), "Grande section", "Mme Tazi", "0634567890");
                etudiants.save(e1);
                etudiants.save(e2);
                etudiants.save(e3);
                absences.save(absence(e1, LocalDate.now().minusDays(3), "Rhume", true));
                absences.save(absence(e2, LocalDate.now().minusDays(1), "Non précisé", false));
            }
        };
    }

    private Etudiant etudiant(String nom, String prenom, LocalDate naissance, String classe, String parent, String tel) {
        Etudiant e = new Etudiant();
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setDateNaissance(naissance);
        e.setClasse(classe);
        e.setNomParent(parent);
        e.setTelephoneParent(tel);
        return e;
    }

    private Absence absence(Etudiant e, LocalDate date, String motif, boolean justifiee) {
        Absence a = new Absence();
        a.setEtudiant(e);
        a.setDateAbsence(date);
        a.setMotif(motif);
        a.setJustifiee(justifiee);
        return a;
    }
}
