package br.edu.ifpb.pweb2.raceapp.controller;

import br.edu.ifpb.pweb2.raceapp.dto.QuestionDto;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.service.QuestionService;
import br.edu.ifpb.pweb2.raceapp.service.RaceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/race/{raceId}/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;
    private final RaceService raceService;

    @GetMapping("/create")
    public String createQuestionForm(@PathVariable Long raceId, Model model) {
        Race race = raceService.findById(raceId);
        model.addAttribute("race", race);
        model.addAttribute("questionDto", new QuestionDto());
        return "question/create";
    }

    @PostMapping("/create")
    public String createQuestionPost(@PathVariable Long raceId, @Valid QuestionDto questionDto, BindingResult result,
                                     Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            Race race = raceService.findById(raceId);
            model.addAttribute("race", race);
            return "question/create";
        }

        questionService.saveQuestion(questionDto, raceId);
        redirectAttributes.addFlashAttribute("successMessage", "Questao adicionada. Voce pode incluir outra.");
        return "redirect:/race/" + raceId + "/questions/create";
    }

}
