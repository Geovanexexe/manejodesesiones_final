package org.geovany.webapp.manejosesion.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.geovany.webapp.manejosesion.models.Categoria;
import org.geovany.webapp.manejosesion.models.Producto;
import org.geovany.webapp.manejosesion.services.ProductoService;
import org.geovany.webapp.manejosesion.services.ProductoServiceJdbcImpl;

import java.io.IOException;
import java.sql.Connection;
import java.util.Optional;

@WebServlet("/producto/form")
public class ProductoFormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Obtenemos la conexión
        Connection conn = (Connection) req.getServletContext().getAttribute("conn");
        ProductoService service = new ProductoServiceJdbcImpl(conn);

        Long id;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0L;
        }

        Producto producto = new Producto();
        producto.setCategoria(new Categoria());

        if (id > 0) {
            Optional<Producto> o = service.porId(id);
            if (o.isPresent()) {
                producto = o.get();
            }
        }

        // Enviamos atributos al JSP
        req.setAttribute("categorias", service.listarCategoria());
        req.setAttribute("producto", producto);

        getServletContext()
                .getRequestDispatcher("/form.jsp")
                .forward(req, resp);
    }
}
