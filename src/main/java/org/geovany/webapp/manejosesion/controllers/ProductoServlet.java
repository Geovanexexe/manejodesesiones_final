/*
 * Estudiante: Geovany
 * Descripción: Servlet que lista los productos desde la base de datos
 *              y delega la presentación a la vista producto.jsp.
 */

package org.geovany.webapp.manejosesion.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.geovany.webapp.manejosesion.models.Producto;
import org.geovany.webapp.manejosesion.services.LoginService;
import org.geovany.webapp.manejosesion.services.LoginServiceSessionImplement;
import org.geovany.webapp.manejosesion.services.ProductoService;
import org.geovany.webapp.manejosesion.services.ProductoServiceJdbcImpl;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

/**
 * Servlet encargado de obtener la lista de productos desde la base de datos
 * y reenviar la información a la página JSP encargada de mostrarla.
 */
@WebServlet({"/productos", "/productos.html"})
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1. Obtenemos la conexión creada por el filtro (PostgreSQL)
        Connection conn = (Connection) req.getAttribute("conn");

        // 2. Usamos el servicio que trabaja con JDBC
        ProductoService service = new ProductoServiceJdbcImpl(conn);
        List<Producto> productos = service.listar();

        // 3. Verificamos si hay un usuario autenticado en sesión
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);
        usernameOptional.ifPresent(username -> req.setAttribute("username", username));

        // 4. Enviamos la lista de productos a la vista
        req.setAttribute("productos", productos);

        // 5. Reenviamos la petición a producto.jsp para mostrar los datos
        getServletContext()
                .getRequestDispatcher("/producto.jsp")
                .forward(req, resp);
    }
}
