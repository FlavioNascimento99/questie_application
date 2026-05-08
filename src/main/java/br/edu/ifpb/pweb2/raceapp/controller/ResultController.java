package br.edu.ifpb.pweb2.raceapp.controller;

import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.model.Result;
import br.edu.ifpb.pweb2.raceapp.service.RaceService;
import br.edu.ifpb.pweb2.raceapp.service.ResultService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/result")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;
    private final RaceService raceService;

    @GetMapping("/{resultId}")
    public String showResult(@PathVariable Long resultId, Model model, HttpSession session) {
        Result result = resultService.findById(resultId);
        model.addAttribute("result", result);
        Player player = (Player) session.getAttribute("player");
        model.addAttribute("playerLogged", player);
        return "result/show";
    }

    @GetMapping("/ranking")
    public String ranking(@RequestParam(required = false) Long raceId,
                          @RequestParam(defaultValue = "all") String period,
                          Model model, HttpSession session) {
        Race selectedRace = raceId != null ? raceService.findById(raceId) : null;
        LocalDateTime createdAfter = resolvePeriodStart(period);
        List<Result> results = resultService.ranking(selectedRace, createdAfter);
        model.addAttribute("results", results);
        model.addAttribute("races", raceService.findAll());
        model.addAttribute("selectedRaceId", raceId);
        model.addAttribute("selectedPeriod", period);
        Player player = (Player) session.getAttribute("player");
        model.addAttribute("playerLogged", player);
        return "result/ranking";
    }

    @GetMapping("/history")
    public String history(Model model, HttpSession session) {
        Player player = (Player) session.getAttribute("player");
        List<Result> results = resultService.findByPlayer(player);
        model.addAttribute("results", results);
        model.addAttribute("totalRaces", results.size());
        model.addAttribute("bestScore", results.stream().mapToInt(Result::getScore).max().orElse(0));
        model.addAttribute("averageScore", results.isEmpty()
                ? 0
                : (int) Math.round(results.stream().mapToInt(Result::getScore).average().orElse(0)));
        model.addAttribute("totalCorrectAnswers", results.stream().mapToInt(Result::getCorrectAnswers).sum());
        model.addAttribute("playerLogged", player);
        return "result/history";
    }

    private LocalDateTime resolvePeriodStart(String period) {
        if (period == null) {
            return null;
        }

        LocalDateTime now = LocalDateTime.now();
        switch (period.toLowerCase()) {
            case "24h":
                return now.minusHours(24);
            case "7d":
                return now.minusDays(7);
            case "30d":
                return now.minusDays(30);
            default:
                return null;
        }
    }

}
