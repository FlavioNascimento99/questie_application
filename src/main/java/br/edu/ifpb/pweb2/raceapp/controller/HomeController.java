package br.edu.ifpb.pweb2.raceapp.controller;

import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.service.RaceService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class HomeController {

    private final RaceService raceService;

    @GetMapping
    public String home(Model model, HttpSession session) {
        Player player = (Player) session.getAttribute("player");
        List<Race> races = (player != null && Boolean.TRUE.equals(player.getAdmin()))
                ? raceService.findAll()
                : raceService.allActiveRaces();
        model.addAttribute("races", races);
        
        return "home";
    }

}
