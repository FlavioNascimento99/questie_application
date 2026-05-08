package br.edu.ifpb.pweb2.raceapp.controller;

import br.edu.ifpb.pweb2.raceapp.dto.AnswerDto;
import br.edu.ifpb.pweb2.raceapp.dto.RaceDto;
import br.edu.ifpb.pweb2.raceapp.dto.ResultDto;
import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Question;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.model.Result;
import br.edu.ifpb.pweb2.raceapp.service.CategorieService;
import br.edu.ifpb.pweb2.raceapp.service.QuestionService;
import br.edu.ifpb.pweb2.raceapp.service.RaceService;
import br.edu.ifpb.pweb2.raceapp.service.ResultService;
import br.edu.ifpb.pweb2.raceapp.session.RaceSession;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Controller
@RequestMapping("/race")
@RequiredArgsConstructor
public class RaceController {

    private final RaceService raceService;
    private final QuestionService questionService;
    private final ResultService resultService;
    private final CategorieService categorieService;

    @GetMapping("/create")
    public String createRaceForm(Model model) {
        model.addAttribute("raceDto", new RaceDto());
        addCategories(model);
        return "race/create";
    }

    @PostMapping("/create")
    public String createRacePost(@Valid RaceDto raceDto, BindingResult result, Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            addCategories(model);
            return "race/create";
        }

        Race race = raceService.saveRace(raceDto);
        redirectAttributes.addFlashAttribute("successMessage", "Corrida criada. Agora adicione as questoes.");
        return "redirect:/race/" + race.getId() + "/questions/create";
    }

    @GetMapping("/{raceId}/details")
    public String raceDetails(@PathVariable Long raceId, Model model) {
        Race race = raceService.findById(raceId);
        List<Question> questions = questionService.findByRace(race);
        model.addAttribute("race", race);
        model.addAttribute("questions", questions);
        return "race/details";
    }

    @GetMapping("/{raceId}/play")
    public String playRace(@PathVariable Long raceId, Model model, HttpSession session,
                           RedirectAttributes redirectAttributes) {
        Race race = raceService.findById(raceId);
        RaceSession raceSession = (RaceSession) session.getAttribute("raceSession");

        if (raceSession == null || !raceSession.getRaceId().equals(raceId)) {
            List<Question> questions = questionService.findByRace(race);

            raceSession = new RaceSession();
            raceSession.setRaceId(raceId);
            raceSession.setQuestions(questions);
            raceSession.setCurrentIndex(0);
            raceSession.setCorrectAnswers(0);
            raceSession.setRaceStartedAt(Instant.now());

            session.setAttribute("raceSession", raceSession);
        }

        int totalTimeSeconds = getTotalTimeSeconds(race);
        long remainingSeconds = totalTimeSeconds > 0
                ? calculateRemainingSeconds(race, raceSession)
                : 0;

        if (totalTimeSeconds > 0 && remainingSeconds <= 0) {
            return finalizeRace(race, raceSession, session, true, redirectAttributes);
        }

        if (raceSession.getCurrentIndex() >= raceSession.getQuestions().size()) {
            return finalizeRace(race, raceSession, session, false, redirectAttributes);
        }

        Question currentQuestion = raceSession.getQuestions().get(raceSession.getCurrentIndex());

        model.addAttribute("race", race);
        model.addAttribute("question", currentQuestion);
        model.addAttribute("questionIndex", raceSession.getCurrentIndex() + 1);
        model.addAttribute("totalQuestions", raceSession.getQuestions().size());
        model.addAttribute("totalTimeSeconds", totalTimeSeconds);
        model.addAttribute("remainingSeconds", remainingSeconds);

        return "race/play";
    }

    @PostMapping("/{raceId}/play")
    public String playRacePost(@PathVariable Long raceId, AnswerDto answerDto, HttpSession session,
                               RedirectAttributes redirectAttributes) {
        RaceSession raceSession = (RaceSession) session.getAttribute("raceSession");

        if (raceSession == null) {
            return "redirect:/race/" + raceId + "/play";
        }

        Race race = raceService.findById(raceId);
        int totalTimeSeconds = getTotalTimeSeconds(race);
        long remainingSeconds = totalTimeSeconds > 0
                ? calculateRemainingSeconds(race, raceSession)
                : 0;

        if (totalTimeSeconds > 0 && remainingSeconds <= 0) {
            return finalizeRace(race, raceSession, session, true, redirectAttributes);
        }

        if (raceSession.getCurrentIndex() < raceSession.getQuestions().size()) {
            Question currentQuestion = raceSession.getQuestions().get(raceSession.getCurrentIndex());

            if (currentQuestion.getAnswer() == answerDto.getAnswer()) {
                raceSession.setCorrectAnswers(raceSession.getCorrectAnswers() + 1);
            }

            raceSession.setCurrentIndex(raceSession.getCurrentIndex() + 1);
        }

        return "redirect:/race/" + raceId + "/play";
    }

    private int getTotalTimeSeconds(Race race) {
        Integer total = race.getTimeSeconds();
        return total != null ? total : 0;
    }

    private long calculateRemainingSeconds(Race race, RaceSession raceSession) {
        int total = getTotalTimeSeconds(race);
        if (total <= 0 || raceSession == null || raceSession.getRaceStartedAt() == null) {
            return 0;
        }

        long elapsed = Duration.between(raceSession.getRaceStartedAt(), Instant.now()).getSeconds();
        long remaining = total - elapsed;
        return Math.max(0, remaining);
    }

    private String finalizeRace(Race race, RaceSession raceSession, HttpSession session,
                                boolean timedOut, RedirectAttributes redirectAttributes) {
        Player player = (Player) session.getAttribute("player");

        ResultDto resultDto = new ResultDto();
        resultDto.setPlayer(player);
        resultDto.setRace(race);
        resultDto.setCorrectAnswers(raceSession.getCorrectAnswers());
        resultDto.setScore(raceSession.getCorrectAnswers());

        Result savedResult = resultService.saveResult(resultDto);

        session.removeAttribute("raceSession");

        if (timedOut) {
            redirectAttributes.addFlashAttribute("errorMessage", "Tempo esgotado! Corrida finalizada.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Corrida finalizada! Confira seu resultado.");
        }

        return "redirect:/result/" + savedResult.getId();
    }

    private void addCategories(Model model) {
        model.addAttribute("categories", categorieService.findAll());
    }
}
