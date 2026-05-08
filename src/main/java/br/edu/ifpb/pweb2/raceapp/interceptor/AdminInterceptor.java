package br.edu.ifpb.pweb2.raceapp.interceptor;

import br.edu.ifpb.pweb2.raceapp.model.Player;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("player") == null) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }

        Player player = (Player) session.getAttribute("player");
        if (player.getAdmin() == null || !player.getAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }

        return true;
    }

}
