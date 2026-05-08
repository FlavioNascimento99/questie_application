package br.edu.ifpb.pweb2.raceapp.controller;

import br.edu.ifpb.pweb2.raceapp.model.Categorie;
import br.edu.ifpb.pweb2.raceapp.service.CategorieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategorieController {

    private final CategorieService categorieService;

    @GetMapping
    public String manage(Model model) {
        model.addAttribute("categorie", new Categorie());
        model.addAttribute("categories", categorieService.findAll());
        return "category/manage";
    }

    @PostMapping
    public String create(@Valid Categorie categorie, BindingResult result, Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categorieService.findAll());
            return "category/manage";
        }

        String name = categorie.getName().trim();
        if (categorieService.existsByNameIgnoreCase(name)) {
            result.rejectValue("name", "duplicate", "Categoria ja existe");
            model.addAttribute("categories", categorieService.findAll());
            return "category/manage";
        }

        categorie.setName(name);
        categorieService.save(categorie);
        redirectAttributes.addFlashAttribute("successMessage", "Categoria criada com sucesso.");
        return "redirect:/categories";
    }

}
