package ma.fstt.absences.controllers;

import jakarta.validation.Valid;
import ma.fstt.absences.entities.Absence;
import ma.fstt.absences.services.AbsenceService;
import ma.fstt.absences.services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/absences")
public class AbsenceController {

    @Autowired
    private AbsenceService absenceService;

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public String liste(@RequestParam(required = false) Long etudiantId, Model model) {
        model.addAttribute("absences", etudiantId == null
                ? absenceService.findAll()
                : absenceService.findByEtudiant(etudiantId));
        model.addAttribute("etudiants", etudiantService.findAll(null));
        model.addAttribute("etudiantId", etudiantId);
        return "absences/liste";
    }

    @GetMapping("/nouvelle")
    public String nouvelle(@RequestParam(required = false) Long etudiantId, Model model) {
        Absence absence = new Absence();
        absence.setDateAbsence(LocalDate.now());
        if (etudiantId != null) {
            absence.setEtudiant(etudiantService.findById(etudiantId));
        }
        return formulaire(absence, model);
    }

    @GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        return formulaire(absenceService.findById(id), model);
    }

    @PostMapping("/enregistrer")
    public String enregistrer(@Valid @ModelAttribute("absence") Absence absence,
                              BindingResult result, Model model, RedirectAttributes redirect) {
        if (absence.getEtudiant() == null || absence.getEtudiant().getId() == null) {
            result.rejectValue("etudiant", "NotNull", "Veuillez choisir un étudiant");
        }
        if (result.hasErrors()) {
            model.addAttribute("etudiants", etudiantService.findAll(null));
            return "absences/formulaire";
        }
        absenceService.save(absence);
        redirect.addFlashAttribute("message", "Absence enregistrée avec succès.");
        return "redirect:/absences";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        absenceService.deleteById(id);
        redirect.addFlashAttribute("message", "Absence supprimée.");
        return "redirect:/absences";
    }

    private String formulaire(Absence absence, Model model) {
        model.addAttribute("absence", absence);
        model.addAttribute("etudiants", etudiantService.findAll(null));
        return "absences/formulaire";
    }
}
