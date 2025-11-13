/*
 * Estudiante: Geovany
 * Clase: LoginServlet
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
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       //Obtengo el objeto de la sesión
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        if (usernameOptional.isPresent()) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {

                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("    <meta charset='UTF-8'>");
                out.println("    <title>Hola " + usernameOptional.get() + "</title>");

                // 🔥 AQUI VA TU CSS INLINE
                out.println("    <style>");
                out.println("        body { font-family: Arial, sans-serif; background: #f5f0ff; margin: 0; padding: 0; }");
                out.println("        .header { background: #5a3fc0; padding: 20px; color: white; text-align:center; }");
                out.println("        .container { width: 60%; margin: 40px auto; background: white; padding: 25px; border-radius: 10px;");
                out.println("                     box-shadow: 0 4px 12px rgba(0,0,0,0.1); }");
                out.println("        h1 { color: #4a2bbf; }");
                out.println("        .btn { display:inline-block; padding:10px 18px; border-radius:8px; text-decoration:none; font-weight:bold; }");
                out.println("        .btn-primary { background:#4a2bbf; color:white; }");
                out.println("        .btn-secondary { background:#bbb0e8; color:black; }");
                out.println("        .actions { margin-top:20px; }");
                out.println("    </style>");
                out.println("</head>");

                out.println("<body>");
                out.println("    <div class='header'><h1>Bienvenido al sistema</h1></div>");

                out.println("    <div class='container'>");
                out.println("        <h1>Hola " + usernameOptional.get() + ", has iniciado sesión con éxito!</h1>");

                out.println("        <div class='actions'>");
                out.println("            <a class='btn btn-primary' href='" + req.getContextPath() + "/index.html'>Volver al inicio</a>");
                out.println("            <a class='btn btn-secondary' href='" + req.getContextPath() + "/logout'>Cerrar sesión</a>");
                out.println("        </div>");
                out.println("    </div>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {

            HttpSession session = req.getSession();
            session.setAttribute("username", username);

            resp.sendRedirect(req.getContextPath() + "/login.html");
        } else {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Lo sentimos no esta autorizado para ingresar a esta página!");
        }
    }
}
