package ma.fstt.absences.controllers;

import jakarta.validation.Valid;
import ma.fstt.absences.entities.Etudiant;
import ma.fstt.absences.services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public String liste(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("etudiants", etudiantService.findAll(q));
        model.addAttribute("q", q);
        return "etudiants/liste";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        return "etudiants/formulaire";
    }

    @GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.findById(id));
        return "etudiants/formulaire";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(@Valid @ModelAttribute("etudiant") Etudiant etudiant,
                              BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "etudiants/formulaire";
        }
        etudiantService.save(etudiant);
        redirect.addFlashAttribute("message", "Étudiant enregistré avec succès.");
        return "redirect:/etudiants";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        etudiantService.deleteById(id);
        redirect.addFlashAttribute("message", "Étudiant supprimé (ainsi que ses absences).");
        return "redirect:/etudiants";
    }
}
