package br.edu.ifpb.pweb2.raceapp.controller;

import br.edu.ifpb.pweb2.raceapp.dto.PlayerDto;
import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.service.PlayerService;
import jakarta.servlet.http.HttpSession;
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
@RequestMapping("/login")
@RequiredArgsConstructor
public class AuthController {

    private final PlayerService playerService;

    @GetMapping
    public String login(Model model) {
        model.addAttribute("playerDto", new PlayerDto());
        return "login";
    }

    @PostMapping
    public String loginPost(@Valid PlayerDto playerDto, BindingResult result, HttpSession session,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "login";
        }

        Player player = playerService.loginOrRegisterPlayer(playerDto);
        session.setAttribute("player", player);
        redirectAttributes.addFlashAttribute("successMessage", "Bem-vindo, " + player.getName() + "!");
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("successMessage", "Voce saiu da sessao.");
        return "redirect:/login";
    }

}
