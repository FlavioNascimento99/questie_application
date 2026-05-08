package br.edu.ifpb.pweb2.raceapp.config;

import br.edu.ifpb.pweb2.raceapp.model.Player;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("playerLogged")
    public Player playerLogged(HttpSession session) {
        return (Player) session.getAttribute("player");
    }
}
