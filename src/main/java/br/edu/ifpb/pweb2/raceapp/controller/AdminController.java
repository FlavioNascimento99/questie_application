package br.edu.ifpb.pweb2.raceapp.controller;

import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Result;
import br.edu.ifpb.pweb2.raceapp.repository.CategorieRepository;
import br.edu.ifpb.pweb2.raceapp.repository.PlayerRepository;
import br.edu.ifpb.pweb2.raceapp.repository.RaceRepository;
import br.edu.ifpb.pweb2.raceapp.repository.ResultRepository;
import br.edu.ifpb.pweb2.raceapp.service.ResultService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final RaceRepository raceRepository;
    private final PlayerRepository playerRepository;
    private final ResultRepository resultRepository;
    private final CategorieRepository categorieRepository;
    private final ResultService resultService;

    @GetMapping
    public String dashboard(Model model, HttpSession session) {
        Player player = (Player) session.getAttribute("player");
        model.addAttribute("playerLogged", player);

        model.addAttribute("totalRaces", raceRepository.count());
        model.addAttribute("activeRaces", raceRepository.countByActiveTrue());
        model.addAttribute("totalPlayers", playerRepository.count());
        model.addAttribute("totalResults", resultRepository.count());
        model.addAttribute("totalCategories", categorieRepository.count());

        List<Result> topResults = resultService.allOrderByScoreDesc().stream().limit(5).toList();
        model.addAttribute("topResults", topResults);

        return "admin/dashboard";
    }
}
