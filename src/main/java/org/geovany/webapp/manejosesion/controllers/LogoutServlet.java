/*
 * Estudiante: Geovany
 * Clase: LogoutServlet
 * Descripción: Servlet que forma parte del sistema de manejo de sesiones y carrito de compras.
 */

package org.geovany.webapp.manejosesion.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.geovany.webapp.manejosesion.services.LoginService;
import org.geovany.webapp.manejosesion.services.LoginServiceSessionImplement;

import java.io.IOException;
import java.util.Optional;
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> username = auth.getUsername(req);

        if (username.isPresent()) {
            HttpSession session = req.getSession();
            session.invalidate();
        }
        resp.sendRedirect(req.getContextPath() + "/login.html");
    }
}
