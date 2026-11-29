# Atelier 5 – Gestion des absences (école maternelle)

Application web MVC Spring Boot (Spring Web, Spring Data JPA, Spring Security, Thymeleaf, PostgreSQL).

## Étape 1 – Diagramme de classes

```mermaid
classDiagram
    class Etudiant {
        Long id
        String nom
        String prenom
        LocalDate dateNaissance
        String classe
        String nomParent
        String telephoneParent
    }
    class Absence {
        Long id
        LocalDate dateAbsence
        String motif
        boolean justifiee
    }
    class AppUser {
        Long id
        String username
        String password
        Role role
    }
    class Role {
        <<enumeration>>
        ADMIN
        ENSEIGNANT
    }
    Etudiant "1" --> "0..*" Absence : a
    AppUser --> Role
```

## Architecture (packages `ma.fstt.absences`)

| Couche | Package | Contenu |
|---|---|---|
| Domaine (étape 2) | `entities` | `Etudiant`, `Absence`, `AppUser`, `Role` |
| Repository (étape 3) | `repositories` | `EtudiantRepository`, `AbsenceRepository`, `AppUserRepository` (Spring Data JPA) |
| Service (étape 4) | `services` | interfaces + implémentations, repositories injectés avec `@Autowired` |
| Contrôleur (étape 5) | `controllers` | `EtudiantController`, `AbsenceController`, `HomeController` |
| Sécurité (étape 6) | `security` | `SecurityConfig` (authentification par formulaire, utilisateurs en base, BCrypt), `DataInitializer` |
| IHM (étape 7) | `resources/templates` | CRUD Thymeleaf des étudiants et des absences |

## Rôles

| Rôle | Étudiants | Absences |
|---|---|---|
| `ADMIN` | lecture + création / modification / suppression | CRUD complet |
| `ENSEIGNANT` | lecture seule | CRUD complet |

Comptes créés au premier démarrage : `admin / admin123` et `prof / prof123` (à changer en production).

## Lancer l'application

**Avec PostgreSQL** (par défaut) :

```sql
CREATE DATABASE absences_db;
```

```bash
# identifiants configurables : DB_USER / DB_PASSWORD (défaut postgres / postgres)
./mvnw spring-boot:run
```

**Sans PostgreSQL** (base H2 en mémoire, pour tester rapidement) :

```bash
./mvnw spring-boot:run "-Dspring-boot.run.profiles=h2"
```

Puis ouvrir <http://localhost:8080>.
